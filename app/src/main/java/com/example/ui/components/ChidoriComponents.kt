package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.ChidoriCoral
import com.example.ui.theme.ChidoriCrimson
import com.example.ui.theme.ChidoriHandFont
import com.example.ui.theme.ChidoriPinkTrack
import com.example.ui.theme.ChidoriRoundedFont
import com.example.ui.theme.ChidoriSuccessGreen
import com.example.ui.theme.LocalChidoriColors
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun ChidoriLogo(
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val toriiSize = if (compact) 40.dp else 78.dp
    val kanjiSize = if (compact) 28.sp else 54.sp
    val subSize = if (compact) 11.sp else 20.sp

    Column(
        modifier = modifier.semantics { contentDescription = "Chidori Japanese Logo" },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_chidori_torii),
                contentDescription = "Chidori Torii Gate",
                modifier = Modifier.size(toriiSize),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.width(if (compact) 6.dp else 10.dp))
            Text(
                text = "千鳥",
                color = ChidoriCrimson,
                fontFamily = ChidoriRoundedFont,
                fontSize = kanjiSize,
                fontWeight = FontWeight.Normal
            )
        }
        Text(
            text = "Chidori Japanese",
            color = ChidoriCrimson,
            fontFamily = ChidoriHandFont,
            fontSize = subSize,
            letterSpacing = if (compact) 2.sp else 3.sp
        )
    }
}

@Composable
fun ChidoriTopAppBar(
    onMenuClick: () -> Unit,
    modifier: Modifier = Modifier,
    onClearChat: (() -> Unit)? = null
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        IconButton(
            onClick = onMenuClick,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .size(48.dp)
                .testTag("menu_button")
        ) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "Open navigation menu",
                tint = ChidoriCrimson,
                modifier = Modifier.size(34.dp)
            )
        }
        ChidoriLogo(
            compact = true,
            modifier = Modifier.align(Alignment.Center)
        )
        if (onClearChat != null) {
            IconButton(
                onClick = onClearChat,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(48.dp)
                    .testTag("clear_chat_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Clear chat history",
                    tint = ChidoriCrimson,
                    modifier = Modifier.size(26.dp)
                )
            }
        }
    }
}

@Composable
fun ChidoriBackButton(
    onClick: () -> Unit,
    label: String? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 10.dp)
            .testTag("back_button"),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Back",
            tint = Color(0xFFBDBDBD),
            modifier = Modifier.size(28.dp)
        )
        if (!label.isNullOrBlank()) {
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                color = Color(0xFFBDBDBD),
                fontFamily = ChidoriHandFont,
                fontSize = 20.sp
            )
        }
    }
}

@Composable
fun ShimenawaEmblem(
    levelLabel: String,
    modifier: Modifier = Modifier,
    size: Dp = 190.dp
) {
    val isCompact = size < 110.dp
    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            val cx = w / 2f
            val cy = h * 0.42f
            val outerR = w * 0.37f

            if (!isCompact) {
                // Outer crimson wreath ring
                drawCircle(
                    color = ChidoriCrimson,
                    radius = outerR,
                    center = Offset(cx, cy),
                    style = Stroke(width = w * 0.048f)
                )

                // Shide zig-zag pendants + center bow ribbons
                val leftShide = Path().apply {
                    moveTo(cx - outerR * 0.62f, cy + outerR * 0.80f)
                    lineTo(cx - outerR * 0.88f, cy + outerR * 1.15f)
                    lineTo(cx - outerR * 0.70f, cy + outerR * 1.24f)
                    lineTo(cx - outerR * 0.96f, cy + outerR * 1.56f)
                    lineTo(cx - outerR * 0.68f, cy + outerR * 1.66f)
                    lineTo(cx - outerR * 0.42f, cy + outerR * 1.18f)
                    close()
                }
                drawPath(leftShide, color = ChidoriCrimson)

                val rightShide = Path().apply {
                    moveTo(cx + outerR * 0.62f, cy + outerR * 0.80f)
                    lineTo(cx + outerR * 0.88f, cy + outerR * 1.15f)
                    lineTo(cx + outerR * 0.70f, cy + outerR * 1.24f)
                    lineTo(cx + outerR * 0.96f, cy + outerR * 1.56f)
                    lineTo(cx + outerR * 0.68f, cy + outerR * 1.66f)
                    lineTo(cx + outerR * 0.42f, cy + outerR * 1.18f)
                    close()
                }
                drawPath(rightShide, color = ChidoriCrimson)

                // Center bow + two ribbon tails
                val ribbonLeft = Path().apply {
                    moveTo(cx - outerR * 0.12f, cy + outerR * 0.95f)
                    lineTo(cx - outerR * 0.36f, cy + outerR * 1.65f)
                    lineTo(cx - outerR * 0.12f, cy + outerR * 1.68f)
                    lineTo(cx, cy + outerR * 1.05f)
                    close()
                }
                drawPath(ribbonLeft, color = ChidoriCrimson)

                val ribbonRight = Path().apply {
                    moveTo(cx + outerR * 0.12f, cy + outerR * 0.95f)
                    lineTo(cx + outerR * 0.36f, cy + outerR * 1.65f)
                    lineTo(cx + outerR * 0.12f, cy + outerR * 1.68f)
                    lineTo(cx, cy + outerR * 1.05f)
                    close()
                }
                drawPath(ribbonRight, color = ChidoriCrimson)

                drawOval(
                    color = ChidoriCrimson,
                    topLeft = Offset(cx - outerR * 0.25f, cy + outerR * 0.85f),
                    size = Size(outerR * 0.50f, outerR * 0.24f)
                )
            }

            // Laurel leaves left and right arcs
            val leafR = outerR * (if (isCompact) 0.95f else 0.74f)
            val leafCenterY = if (isCompact) h * 0.52f else cy
            for (side in listOf(-1f, 1f)) {
                for (i in 0..8) {
                    val angleDeg = 90f + side * (22f + i * 15f)
                    val rad = Math.toRadians(angleDeg.toDouble())
                    val lx = cx + (leafR * cos(rad)).toFloat()
                    val ly = leafCenterY + (leafR * sin(rad)).toFloat()
                    drawOval(
                        color = ChidoriCrimson,
                        topLeft = Offset(lx - w * 0.025f, ly - w * 0.014f),
                        size = Size(w * 0.052f, w * 0.028f)
                    )
                }
            }
        }

        Text(
            text = levelLabel,
            color = ChidoriCoral,
            fontFamily = ChidoriRoundedFont,
            fontWeight = FontWeight.ExtraBold,
            fontSize = if (isCompact) (size.value * 0.27f).sp else (size.value * 0.21f).sp,
            modifier = Modifier.padding(bottom = if (isCompact) 0.dp else size * 0.16f)
        )
    }
}

@Composable
fun KitsuneAvatar(modifier: Modifier = Modifier, size: Dp = 96.dp) {
    Surface(
        modifier = modifier.size(size),
        shape = CircleShape,
        color = Color.White,
        shadowElevation = 2.dp
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(size * 0.14f)) {
            val w = this.size.width
            val h = this.size.height
            val stroke = Stroke(width = w * 0.055f, cap = StrokeCap.Round)

            // Mask outline with pointed ears
            val mask = Path().apply {
                moveTo(w * 0.15f, h * 0.42f)
                lineTo(w * 0.18f, h * 0.06f)
                lineTo(w * 0.40f, h * 0.24f)
                quadraticTo(w * 0.50f, h * 0.20f, w * 0.60f, h * 0.24f)
                lineTo(w * 0.82f, h * 0.06f)
                lineTo(w * 0.85f, h * 0.42f)
                quadraticTo(w * 0.92f, h * 0.68f, w * 0.50f, h * 0.94f)
                quadraticTo(w * 0.08f, h * 0.68f, w * 0.15f, h * 0.42f)
                close()
            }
            drawPath(mask, color = ChidoriCrimson, style = stroke)

            // Inner ear triangles
            val leftEar = Path().apply {
                moveTo(w * 0.22f, h * 0.34f)
                lineTo(w * 0.23f, h * 0.16f)
                lineTo(w * 0.34f, h * 0.26f)
                close()
            }
            val rightEar = Path().apply {
                moveTo(w * 0.78f, h * 0.34f)
                lineTo(w * 0.77f, h * 0.16f)
                lineTo(w * 0.66f, h * 0.26f)
                close()
            }
            drawPath(leftEar, color = ChidoriCrimson)
            drawPath(rightEar, color = ChidoriCrimson)

            // Forehead flame mark
            drawOval(
                color = ChidoriCrimson,
                topLeft = Offset(w * 0.47f, h * 0.29f),
                size = Size(w * 0.06f, h * 0.15f)
            )
            // Slanted fox eyes
            drawLine(
                color = ChidoriCrimson,
                start = Offset(w * 0.26f, h * 0.46f),
                end = Offset(w * 0.42f, h * 0.54f),
                strokeWidth = w * 0.065f,
                cap = StrokeCap.Round
            )
            drawLine(
                color = ChidoriCrimson,
                start = Offset(w * 0.74f, h * 0.46f),
                end = Offset(w * 0.58f, h * 0.54f),
                strokeWidth = w * 0.065f,
                cap = StrokeCap.Round
            )
            // Whisker markings & nose
            drawOval(
                color = ChidoriCrimson,
                topLeft = Offset(w * 0.46f, h * 0.74f),
                size = Size(w * 0.08f, h * 0.06f)
            )
            drawLine(ChidoriCrimson, Offset(w * 0.22f, h * 0.64f), Offset(w * 0.37f, h * 0.68f), w * 0.045f, StrokeCap.Round)
            drawLine(ChidoriCrimson, Offset(w * 0.78f, h * 0.64f), Offset(w * 0.63f, h * 0.68f), w * 0.045f, StrokeCap.Round)
        }
    }
}

@Composable
fun AiSwirlBadge(modifier: Modifier = Modifier, size: Dp = 36.dp) {
    Surface(
        modifier = modifier.size(size),
        shape = CircleShape,
        color = Color.White,
        shadowElevation = 2.dp
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(3.dp)) {
            val r = this.size.minDimension / 2f
            val c = Offset(this.size.width / 2f, this.size.height / 2f)
            drawCircle(color = ChidoriCrimson, radius = r * 0.92f, center = c, style = Stroke(width = r * 0.14f))
            drawCircle(color = ChidoriCrimson, radius = r * 0.52f, center = c, style = Stroke(width = r * 0.11f))
            drawCircle(color = ChidoriCrimson, radius = r * 0.19f, center = c)
            for (angle in listOf(0, 120, 240)) {
                val rad = Math.toRadians(angle.toDouble())
                val tx = c.x + (r * 0.52f * cos(rad)).toFloat()
                val ty = c.y + (r * 0.52f * sin(rad)).toFloat()
                drawCircle(color = ChidoriCrimson, radius = r * 0.16f, center = Offset(tx, ty))
            }
        }
    }
}

@Composable
fun Pen(modifier: Modifier = Modifier, size: Dp = 32.dp) {
    Surface(
        modifier = modifier.size(size),
        shape = CircleShape,
        color = Color.Transparent
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(2.dp)) {
            val w = this.size.width
            val h = this.size.height
            val strokeWidth = w * 0.085f
            val stroke = Stroke(width = strokeWidth, cap = StrokeCap.Round, join = androidx.compose.ui.graphics.StrokeJoin.Round)

            // 1. Nib body outline
            val nibPath = Path().apply {
                moveTo(w * 0.22f, h * 0.22f)
                lineTo(w * 0.70f, h * 0.28f)
                lineTo(w * 0.74f, h * 0.50f)
                lineTo(w * 0.58f, h * 0.66f)
                lineTo(w * 0.36f, h * 0.58f)
                close()
            }
            drawPath(nibPath, color = ChidoriCrimson, style = stroke)

            // 2. Collar / band at bottom-right
            val collarPath = Path().apply {
                moveTo(w * 0.52f, h * 0.72f)
                lineTo(w * 0.70f, h * 0.54f)
                lineTo(w * 0.82f, h * 0.66f)
                lineTo(w * 0.64f, h * 0.84f)
                close()
            }
            drawPath(collarPath, color = ChidoriCrimson, style = stroke)

            // 3. Breather hole near center
            val centerCircle = Offset(w * 0.46f, h * 0.46f)
            drawCircle(
                color = ChidoriCrimson,
                radius = w * 0.08f,
                center = centerCircle,
                style = stroke
            )

            // 4. Slit line from breather hole to tip
            drawLine(
                color = ChidoriCrimson,
                start = centerCircle,
                end = Offset(w * 0.22f, h * 0.22f),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )
        }
    }
}

@Composable
fun ChidoriRingChart(
    percentage: Int,
    passedGreen: Boolean = false,
    size: Dp = 175.dp,
    centerTextSize: Int = 40,
    modifier: Modifier = Modifier
) {
    val pct = percentage.coerceIn(0, 100)
    val arcColor = if (passedGreen) ChidoriSuccessGreen else ChidoriCrimson
    val textColor = if (passedGreen) MaterialTheme.colorScheme.onBackground else ChidoriCrimson

    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val innerStroke = this.size.minDimension * 0.06f
            val outerStroke = this.size.minDimension * 0.11f
            val diameter = this.size.minDimension

            drawCircle(
                color = ChidoriPinkTrack,
                radius = (diameter - outerStroke * 2.2f) / 2f,
                style = Stroke(width = innerStroke)
            )
            drawArc(
                color = arcColor,
                startAngle = -90f,
                sweepAngle = (pct / 100f) * 360f,
                useCenter = false,
                topLeft = Offset(outerStroke / 2f, outerStroke / 2f),
                size = Size(diameter - outerStroke, diameter - outerStroke),
                style = Stroke(width = outerStroke, cap = StrokeCap.Butt)
            )
        }
        Text(
            text = "$pct%",
            color = textColor,
            fontFamily = ChidoriHandFont,
            fontSize = centerTextSize.sp
        )
    }
}

@Composable
fun ChidoriProgressBar(
    percentage: Double,
    modifier: Modifier = Modifier
) {
    val pct = percentage.coerceIn(0.0, 100.0)
    val pctInt = pct.roundToInt()
    val colors = LocalChidoriColors.current

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(22.dp)
            .clip(RoundedCornerShape(11.dp))
            .background(colors.cardGray)
    ) {
        if (pct > 0.0) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth((pct / 100.0).toFloat().coerceAtLeast(0.05f))
                    .clip(RoundedCornerShape(11.dp))
                    .background(ChidoriCrimson)
            )
        }
        Text(
            text = "$pctInt%",
            color = if (pctInt >= 90) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
            fontFamily = ChidoriRoundedFont,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 10.dp)
        )
    }
}

@Composable
fun ChidoriPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = ChidoriCrimson,
            contentColor = Color.White,
            disabledContainerColor = ChidoriPinkTrack,
            disabledContentColor = Color.White
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
        modifier = modifier
            .height(54.dp)
            .widthIn(min = 200.dp)
    ) {
        Text(
            text = text,
            fontFamily = ChidoriRoundedFont,
            fontSize = 19.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun ChidoriOptionPill(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val container = if (selected) ChidoriCrimson else ChidoriCoral
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
            .shadow(4.dp, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        color = container,
        shape = RoundedCornerShape(18.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = Color.White,
                fontFamily = ChidoriHandFont,
                fontSize = 20.sp,
                textAlign = TextAlign.Center,
                maxLines = 2
            )
        }
    }
}

@Composable
fun ChidoriFloatingAskInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSubmit: () -> Unit,
    placeholder: String = "Ask me anything",
    enabled: Boolean = true,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(28.dp))
            .border(3.dp, ChidoriCrimson, RoundedCornerShape(28.dp)),
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 10.dp, top = 6.dp, bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.weight(1f)) {
                if (value.isEmpty()) {
                    Text(
                        text = placeholder,
                        color = ChidoriCoral.copy(alpha = 0.7f),
                        fontFamily = ChidoriHandFont,
                        fontSize = 20.sp
                    )
                }
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    singleLine = true,
                    enabled = enabled,
                    textStyle = TextStyle(
                        color = MaterialTheme.colorScheme.onSurface,
                        fontFamily = ChidoriRoundedFont,
                        fontSize = 16.sp
                    ),
                    cursorBrush = SolidColor(ChidoriCrimson),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(onSend = { if (value.isNotBlank()) onSubmit() }),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("ask_anything_input")
                )
            }
            IconButton(
                onClick = onSubmit,
                enabled = enabled && value.isNotBlank(),
                modifier = Modifier
                    .size(48.dp)
                    .testTag("ask_anything_send")
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowUpward,
                    contentDescription = "Send prompt to Chidori AI",
                    tint = ChidoriCrimson,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}

@Composable
fun ChidoriDrawerContent(
    username: String,
    currentRoute: String,
    onNavigate: (String) -> Unit,
    onClose: () -> Unit
) {
    ModalDrawerSheet(
        drawerContainerColor = MaterialTheme.colorScheme.surface,
        modifier = Modifier.width(290.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                IconButton(
                    onClick = onClose,
                    modifier = Modifier.size(48.dp).testTag("drawer_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close drawer",
                        tint = ChidoriCrimson,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            DrawerNavRow(
                title = "Home",
                isSelected = currentRoute == "home" || currentRoute.startsWith("topics") || currentRoute.startsWith("lesson"),
                icon = {
                    Image(
                        painter = painterResource(id = R.drawable.ic_chidori_torii),
                        contentDescription = null,
                        modifier = Modifier.size(32.dp)
                    )
                },
                onClick = {
                    onClose()
                    onNavigate("home")
                },
                testTag = "drawer_home"
            )

            Spacer(modifier = Modifier.height(14.dp))

            DrawerNavRow(
                title = "Word Bank",
                isSelected = currentRoute.startsWith("word_bank") || currentRoute.startsWith("word_detail"),
                icon = {
                    Icon(
                        imageVector = Icons.Default.AutoStories,
                        contentDescription = null,
                        tint = ChidoriCrimson,
                        modifier = Modifier.size(30.dp)
                    )
                },
                onClick = {
                    onClose()
                    onNavigate("word_bank")
                },
                testTag = "drawer_word_bank"
            )

            Spacer(modifier = Modifier.height(14.dp))

            DrawerNavRow(
                title = "AI Chat",
                isSelected = currentRoute == "ai_chat",
                icon = { AiSwirlBadge(size = 32.dp) },
                onClick = {
                    onClose()
                    onNavigate("ai_chat")
                },
                testTag = "drawer_ai_chat"
            )

            Spacer(modifier = Modifier.height(14.dp))

            DrawerNavRow(
                title = "Writing",
                isSelected = currentRoute == "writing",
                icon = { Pen(size = 32.dp) },
                onClick = {
                    onClose()
                    onNavigate("writing")
                },
                testTag = "drawer_writing"
            )

            Spacer(modifier = Modifier.height(14.dp))

            DrawerNavRow(
                title = "Reading",
                isSelected = currentRoute == "reading",
                icon = {
                    Icon(
                        imageVector = Icons.Default.Book,
                        contentDescription = null,
                        tint = ChidoriCrimson,
                        modifier = Modifier.size(30.dp)
                    )
                },
                onClick = {
                    onClose()
                    onNavigate("reading")
                },
                testTag = "drawer_reading"
            )

            Spacer(modifier = Modifier.weight(1f))
            HorizontalDivider(color = LocalChidoriColors.current.cardGray)
            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable {
                        onClose()
                        onNavigate("profile")
                    }
                    .padding(vertical = 8.dp)
                    .testTag("drawer_profile"),
                verticalAlignment = Alignment.CenterVertically
            ) {
                KitsuneAvatar(size = 56.dp)
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = username.ifBlank { "Student" },
                        color = ChidoriCrimson,
                        fontFamily = ChidoriHandFont,
                        fontSize = 20.sp
                    )
                    Text(
                        text = "view profile >",
                        color = LocalChidoriColors.current.mutedText,
                        fontFamily = ChidoriHandFont,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun DrawerNavRow(
    title: String,
    isSelected: Boolean,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    testTag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(if (isSelected) LocalChidoriColors.current.pinkContainer.copy(alpha = 0.35f) else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 12.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically
    ) {
        icon()
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            color = if (isSelected) ChidoriCrimson else MaterialTheme.colorScheme.onSurface,
            fontFamily = ChidoriHandFont,
            fontSize = 24.sp
        )
    }
}

fun calculateWordCount(text: String): Int {
    if (text.isBlank()) return 0
    val trimmed = text.trim()
    val parts = trimmed.split(Regex("\\s+"))
    var count = 0
    for (part in parts) {
        if (part.isBlank()) continue
        val hasJapanese = part.any { ch ->
            ch in '\u3040'..'\u309F' || // Hiragana
            ch in '\u30A0'..'\u30FF' || // Katakana
            ch in '\u4E00'..'\u9FFF'    // Kanji
        }
        if (hasJapanese) {
            count += part.count { ch -> !ch.isWhitespace() }
        } else {
            count += 1
        }
    }
    return count
}

@Composable
fun FormattedMarkdownText(
    text: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    val cleanedText = text
        .replace(Regex("```[a-zA-Z]*"), "")
        .replace("```", "")

    val lines = cleanedText.split("\n")
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        for (line in lines) {
            val trimmed = line.trim()
            if (trimmed.isEmpty()) {
                Spacer(modifier = Modifier.height(2.dp))
                continue
            }

            val isDivider = trimmed.matches(Regex("^(-{3,}|\\*{3,}|_{3,})$"))
            if (isDivider) {
                HorizontalDivider(
                    color = color.copy(alpha = 0.45f),
                    thickness = 1.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                )
                continue
            }

            val headerLevel = when {
                trimmed.startsWith("###") -> 3
                trimmed.startsWith("##") -> 2
                trimmed.startsWith("#") -> 1
                else -> 0
            }

            val isBullet = trimmed.startsWith("- ") || trimmed.startsWith("* ") || trimmed.startsWith("• ") || trimmed.startsWith("+ ") ||
                (trimmed.length > 2 && trimmed[0] in listOf('-', '*', '+') && trimmed[1] == ' ')

            val isBlockquote = trimmed.startsWith("> ")

            val contentWithoutPrefix = when {
                headerLevel > 0 -> trimmed.removePrefix("#".repeat(headerLevel)).trim()
                isBullet -> {
                    if (trimmed.startsWith("-") || trimmed.startsWith("*") || trimmed.startsWith("•") || trimmed.startsWith("+")) {
                        trimmed.substring(1).trim()
                    } else trimmed
                }
                isBlockquote -> trimmed.removePrefix(">").trim()
                else -> trimmed
            }

            val annotatedString = buildAnnotatedString {
                val normalized = contentWithoutPrefix
                    .replace("<b>", "**")
                    .replace("</b>", "**")
                    .replace("<strong>", "**")
                    .replace("</strong>", "**")

                val regex = "(\\*\\*|\\*)(.*?)\\1".toRegex()
                var lastIndex = 0
                val matches = regex.findAll(normalized)

                for (match in matches) {
                    val range = match.range
                    if (range.first > lastIndex) {
                        append(normalized.substring(lastIndex, range.first))
                    }
                    val boldText = match.groupValues[2]
                    pushStyle(SpanStyle(fontWeight = FontWeight.Bold))
                    append(boldText)
                    pop()
                    lastIndex = range.last + 1
                }
                if (lastIndex < normalized.length) {
                    val remaining = normalized.substring(lastIndex).replace("**", "").replace("*", "")
                    append(remaining)
                }
            }

            val fontSize = when (headerLevel) {
                1 -> 18.sp
                2 -> 17.sp
                3 -> 16.sp
                else -> 15.sp
            }

            val fontWeight = if (headerLevel > 0) FontWeight.Bold else FontWeight.Normal
            val textAlign = if (headerLevel > 0) TextAlign.Start else TextAlign.Justify

            when {
                isBullet -> {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(start = 4.dp),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "• ",
                            color = color,
                            fontFamily = ChidoriRoundedFont,
                            fontSize = fontSize,
                            fontWeight = FontWeight.Bold,
                            lineHeight = 22.sp
                        )
                        Text(
                            text = annotatedString,
                            color = color,
                            fontFamily = ChidoriRoundedFont,
                            fontSize = fontSize,
                            fontWeight = fontWeight,
                            lineHeight = 22.sp,
                            textAlign = TextAlign.Justify,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                isBlockquote -> {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(2.dp, color.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = annotatedString,
                            color = color.copy(alpha = 0.9f),
                            fontFamily = ChidoriRoundedFont,
                            fontSize = fontSize,
                            fontStyle = FontStyle.Italic,
                            lineHeight = 22.sp,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
                else -> {
                    Text(
                        text = annotatedString,
                        color = color,
                        fontFamily = ChidoriRoundedFont,
                        fontSize = fontSize,
                        fontWeight = fontWeight,
                        lineHeight = 22.sp,
                        textAlign = textAlign,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
fun AiBubbleWithBadge(
    text: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(end = 16.dp)
    ) {
        Surface(
            modifier = Modifier
                .padding(start = 12.dp, top = 14.dp)
                .fillMaxWidth(),
            color = ChidoriCrimson,
            shape = RoundedCornerShape(
                topStart = 6.dp,
                topEnd = 20.dp,
                bottomStart = 20.dp,
                bottomEnd = 20.dp
            )
        ) {
            FormattedMarkdownText(
                text = text,
                color = Color.White,
                modifier = Modifier.padding(start = 28.dp, end = 18.dp, top = 14.dp, bottom = 16.dp)
            )
        }
        AiSwirlBadge(
            size = 38.dp,
            modifier = Modifier.align(Alignment.TopStart)
        )
    }
}
