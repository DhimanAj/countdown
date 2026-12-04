package com.example.countdown

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.drawWithCache

// Color Palette inspired by natural botanical aesthetic
val ParchmentCardBg = Color(0xFFFAF5EA)
val ParchmentBorder = Color(0xFFE2D6C1)
val DarkBrownText = Color(0xFF3B2213)
val MediumBrownText = Color(0xFF5A4130)
val TerracottaBadge = Color(0xFFBA502A)
val TerracottaBadgeText = Color(0xFFFFFFFF)
val GoldAccent = Color(0xFFCBA135)
val LeafGreenMedium = Color(0xFF4A6B53)

val BackgroundGradientColors = listOf(
    Color(0xFF192D21),
    Color(0xFF2B4734),
    Color(0xFF43654D),
    Color(0xFF2A4433),
    Color(0xFF17291E)
)

val FoliageTopColors = listOf(
    Color(0xFF385542).copy(alpha = 0.8f),
    Color(0xFF4C6E56).copy(alpha = 0.75f),
    Color(0xFF6A8E74).copy(alpha = 0.7f),
    Color(0xFF8CAD95).copy(alpha = 0.6f)
)

val FoliageBottomColors = listOf(
    Color(0xFF284031).copy(alpha = 0.85f),
    Color(0xFF3D5C46).copy(alpha = 0.75f),
    Color(0xFF5A7E64).copy(alpha = 0.65f)
)

// 1. Structured Data Model for 7-Day Countdown Checklist
data class MilestoneItemData(
    val tMinusText: String,
    val titleText: String,
    val description: String,
    val iconType: IconType
)

enum class IconType {
    PLAN,           // T-6: Plan & Organize
    START,          // T-5: Start Strong
    MOMENTUM,       // T-4: Build Momentum
    DEVELOPMENT,    // T-3: Core Development
    REMAINING,      // T-2: Complete Remaining Work
    REVIEW,         // T-1: Review & Polish
    SUBMIT          // T-0: Final Submission
}

val Default7DayMilestones = listOf(
    MilestoneItemData(
        tMinusText = "T-6 Days (Dec 5):",
        titleText = "PLAN & ORGANIZE",
        description = "Break the project into manageable tasks and establish priorities.",
        iconType = IconType.PLAN
    ),
    MilestoneItemData(
        tMinusText = "T-5 Days (Dec 6):",
        titleText = "START STRONG",
        description = "Begin the most important tasks and establish initial progress.",
        iconType = IconType.START
    ),
    MilestoneItemData(
        tMinusText = "T-4 Days (Dec 7):",
        titleText = "BUILD MOMENTUM",
        description = "Complete the next major tasks and track your progress.",
        iconType = IconType.MOMENTUM
    ),
    MilestoneItemData(
        tMinusText = "T-3 Days (Dec 8):",
        titleText = "CORE DEVELOPMENT",
        description = "Focus on the most challenging project components and make substantial progress.",
        iconType = IconType.DEVELOPMENT
    ),
    MilestoneItemData(
        tMinusText = "T-2 Days (Dec 9):",
        titleText = "COMPLETE REMAINING WORK",
        description = "Finish the remaining major tasks and resolve pending issues.",
        iconType = IconType.REMAINING
    ),
    MilestoneItemData(
        tMinusText = "T-1 Day (Dec 10):",
        titleText = "REVIEW & POLISH",
        description = "Check for errors, improve quality and prepare the final version.",
        iconType = IconType.REVIEW
    ),
    MilestoneItemData(
        tMinusText = "T-0 Day (Dec 11):",
        titleText = "FINAL SUBMISSION",
        description = "Perform final checks and submit the completed project before the deadline.",
        iconType = IconType.SUBMIT
    )
)

@Composable
fun LockScreenWallpaper(
    modifier: Modifier = Modifier,
    daysLeftText: String = "6 DAYS LEFT!",
    milestones: List<MilestoneItemData> = Default7DayMilestones
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = BackgroundGradientColors
                )
            )
    ) {
        // Soft Botanical Background Canvas (Bokeh, Foliage, Vines, Leaves, Floral Accents)
        BotanicalBackgroundCanvas(modifier = Modifier.fillMaxSize())

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Upper section (approx 23% height) clean & uncluttered for lock screen clock/date/notifications
            Spacer(modifier = Modifier.fillMaxHeight(0.23f))

            // Main Central Parchment Card containing all 7 milestones
            ParchmentCard(
                daysLeftText = daysLeftText,
                milestones = milestones,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            )

            // Bottom padding safe zone for lock screen home bar / unlock gesture
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun ParchmentCard(
    daysLeftText: String,
    milestones: List<MilestoneItemData>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .shadow(
                elevation = 16.dp,
                shape = RoundedCornerShape(22.dp),
                ambientColor = Color.Black.copy(alpha = 0.45f),
                spotColor = Color.Black.copy(alpha = 0.45f)
            )
            .border(
                width = 1.5.dp,
                color = ParchmentBorder,
                shape = RoundedCornerShape(22.dp)
            ),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = ParchmentCardBg.copy(alpha = 0.96f)
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {
            // Inner decorative border frame & corner botanical leaf illustrations
            CardDecorationCanvas(modifier = Modifier.fillMaxSize())

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 4.dp, vertical = 2.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top Header Section
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Spacer(modifier = Modifier.height(2.dp))

                    // Dynamic Terracotta Badge (e.g. "6 DAYS LEFT!")
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(TerracottaBadge)
                            .padding(horizontal = 14.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = daysLeftText,
                            color = TerracottaBadgeText,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.1.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Title 1: T-MINUS COUNTDOWN:
                    Text(
                        text = "T-MINUS COUNTDOWN:",
                        color = DarkBrownText,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.4.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(1.dp))

                    // Title 2: WORK PROJECT with botanical leaf accents
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "🌿 ",
                            fontSize = 13.sp
                        )
                        Text(
                            text = "WORK PROJECT",
                            color = DarkBrownText,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.ExtraBold,
                            fontFamily = FontFamily.Serif,
                            letterSpacing = 0.6.sp,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = " 🌿",
                            fontSize = 13.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(3.dp))

                    // Gold flourish divider line
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth(0.65f)
                            .padding(vertical = 1.dp)
                    ) {
                        HorizontalDivider(
                            modifier = Modifier.weight(1f),
                            thickness = 1.dp,
                            color = GoldAccent.copy(alpha = 0.6f)
                        )
                        Text(
                            text = " ✦ ",
                            color = GoldAccent,
                            fontSize = 8.sp
                        )
                        HorizontalDivider(
                            modifier = Modifier.weight(1f),
                            thickness = 1.dp,
                            color = GoldAccent.copy(alpha = 0.6f)
                        )
                    }
                }

                // 7-Day Milestones Checklist Section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    milestones.forEach { milestone ->
                        MilestoneRow(data = milestone)
                    }
                }

                // Bottom Motto Section
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 2.dp)
                ) {
                    HorizontalDivider(
                        modifier = Modifier
                            .fillMaxWidth(0.85f)
                            .padding(bottom = 4.dp),
                        thickness = 1.dp,
                        color = ParchmentBorder
                    )

                    Text(
                        text = "2 HOURS A DAY · ONE STEP AT A TIME",
                        color = DarkBrownText,
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun MilestoneRow(
    data: MilestoneItemData
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFFF4EDE0).copy(alpha = 0.85f))
            .border(
                width = 1.dp,
                color = ParchmentBorder.copy(alpha = 0.7f),
                shape = RoundedCornerShape(10.dp)
            )
            .padding(horizontal = 8.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Empty Checkbox
        Box(
            modifier = Modifier
                .padding(end = 7.dp)
                .size(16.dp)
                .border(
                    width = 1.8.dp,
                    color = DarkBrownText,
                    shape = RoundedCornerShape(3.5.dp)
                )
                .background(Color.White.copy(alpha = 0.9f))
        )

        // Text Content
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            color = TerracottaBadge,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        )
                    ) {
                        append("${data.tMinusText} ")
                    }
                    withStyle(
                        style = SpanStyle(
                            color = DarkBrownText,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 10.sp,
                            letterSpacing = 0.1.sp
                        )
                    ) {
                        append(data.titleText)
                    }
                },
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(1.dp))

            Text(
                text = data.description,
                color = MediumBrownText,
                fontSize = 9.sp,
                lineHeight = 12.sp,
                fontWeight = FontWeight.Normal,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }

        Spacer(modifier = Modifier.width(5.dp))

        // Decorative Canvas Icon on right side
        MilestoneIconCanvas(
            iconType = data.iconType,
            modifier = Modifier.size(26.dp)
        )
    }
}

@Composable
fun MilestoneIconCanvas(
    iconType: IconType,
    modifier: Modifier = Modifier
) {
    Spacer(modifier = modifier.drawWithCache {
        onDrawBehind {
            val w = size.width
            val h = size.height

            // Soft circle background container for icon
            drawCircle(
                color = Color(0xFFE8DFC8),
                radius = w / 2f,
                center = Offset(w / 2f, h / 2f)
            )
            drawCircle(
                color = ParchmentBorder.copy(alpha = 0.6f),
                radius = w / 2f,
                center = Offset(w / 2f, h / 2f),
                style = Stroke(width = 1.dp.toPx())
            )

            when (iconType) {
                IconType.PLAN -> {
                    // Clipboard / Plan Notepad
                    val left = w * 0.32f
                    val top = h * 0.24f
                    val right = w * 0.68f
                    val bottom = h * 0.76f

                    drawRoundRect(
                        color = Color.White,
                        topLeft = Offset(left, top),
                        size = Size(right - left, bottom - top),
                        cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
                    )
                    drawRoundRect(
                        color = DarkBrownText,
                        topLeft = Offset(left, top),
                        size = Size(right - left, bottom - top),
                        cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()),
                        style = Stroke(width = 1.2.dp.toPx())
                    )
                    drawRect(
                        color = TerracottaBadge,
                        topLeft = Offset(w * 0.42f, h * 0.2f),
                        size = Size(w * 0.16f, h * 0.08f)
                    )
                    drawLine(
                        color = LeafGreenMedium,
                        start = Offset(w * 0.4f, h * 0.42f),
                        end = Offset(w * 0.6f, h * 0.42f),
                        strokeWidth = 1.2.dp.toPx()
                    )
                    drawLine(
                        color = LeafGreenMedium,
                        start = Offset(w * 0.4f, h * 0.56f),
                        end = Offset(w * 0.6f, h * 0.56f),
                        strokeWidth = 1.2.dp.toPx()
                    )
                }
                IconType.START -> {
                    // Target / Flag Icon
                    val cx = w * 0.45f
                    val cy = h * 0.5f
                    drawCircle(
                        color = TerracottaBadge,
                        radius = w * 0.22f,
                        center = Offset(cx, cy),
                        style = Stroke(width = 1.5.dp.toPx())
                    )
                    drawCircle(
                        color = LeafGreenMedium,
                        radius = w * 0.12f,
                        center = Offset(cx, cy)
                    )
                }
                IconType.MOMENTUM -> {
                    // Growth Leaf / Momentum Arrow Icon
                    val path = Path().apply {
                        moveTo(w * 0.3f, h * 0.7f)
                        quadraticTo(w * 0.3f, h * 0.3f, w * 0.7f, h * 0.3f)
                        quadraticTo(w * 0.7f, h * 0.7f, w * 0.3f, h * 0.7f)
                    }
                    drawPath(path, color = LeafGreenMedium)
                    drawLine(
                        color = DarkBrownText,
                        start = Offset(w * 0.3f, h * 0.7f),
                        end = Offset(w * 0.65f, h * 0.35f),
                        strokeWidth = 1.2.dp.toPx()
                    )
                }
                IconType.DEVELOPMENT -> {
                    // Gear / Development Wrench Icon
                    val cx = w * 0.5f
                    val cy = h * 0.5f
                    drawCircle(
                        color = DarkBrownText,
                        radius = w * 0.22f,
                        center = Offset(cx, cy),
                        style = Stroke(width = 1.8.dp.toPx())
                    )
                    drawCircle(
                        color = GoldAccent,
                        radius = w * 0.1f,
                        center = Offset(cx, cy)
                    )
                }
                IconType.REMAINING -> {
                    // Hourglass / Clock Icon
                    val cx = w * 0.5f
                    val cy = h * 0.5f
                    drawCircle(
                        color = DarkBrownText,
                        radius = w * 0.22f,
                        center = Offset(cx, cy),
                        style = Stroke(width = 1.5.dp.toPx())
                    )
                    drawLine(
                        color = TerracottaBadge,
                        start = Offset(cx, cy),
                        end = Offset(cx, cy - w * 0.14f),
                        strokeWidth = 1.5.dp.toPx()
                    )
                    drawLine(
                        color = TerracottaBadge,
                        start = Offset(cx, cy),
                        end = Offset(cx + w * 0.12f, cy),
                        strokeWidth = 1.5.dp.toPx()
                    )
                }
                IconType.REVIEW -> {
                    // Magnifying Glass / Checklist Icon
                    val cx = w * 0.46f
                    val cy = h * 0.44f
                    val r = w * 0.18f

                    drawCircle(
                        color = DarkBrownText,
                        radius = r,
                        center = Offset(cx, cy),
                        style = Stroke(width = 1.5.dp.toPx())
                    )
                    drawLine(
                        color = DarkBrownText,
                        start = Offset(cx + r * 0.7f, cy + r * 0.7f),
                        end = Offset(w * 0.74f, h * 0.74f),
                        strokeWidth = 2.dp.toPx()
                    )
                    val path = Path().apply {
                        moveTo(w * 0.36f, h * 0.44f)
                        lineTo(w * 0.44f, h * 0.52f)
                        lineTo(w * 0.56f, h * 0.36f)
                    }
                    drawPath(
                        path = path,
                        color = LeafGreenMedium,
                        style = Stroke(width = 1.5.dp.toPx())
                    )
                }
                IconType.SUBMIT -> {
                    // Submission Ribbon Badge
                    val cx = w * 0.5f
                    val cy = h * 0.42f
                    val r = w * 0.2f

                    drawCircle(
                        color = TerracottaBadge,
                        radius = r,
                        center = Offset(cx, cy)
                    )
                    drawCircle(
                        color = GoldAccent,
                        radius = r * 0.45f,
                        center = Offset(cx, cy)
                    )
                    val p = Path().apply {
                        moveTo(cx - r * 0.5f, cy + r * 0.7f)
                        lineTo(cx - r * 0.7f, h * 0.82f)
                        lineTo(cx - r * 0.2f, h * 0.74f)
                        lineTo(cx, cy + r * 0.8f)
                        lineTo(cx + r * 0.2f, h * 0.74f)
                        lineTo(cx + r * 0.7f, h * 0.82f)
                        lineTo(cx + r * 0.5f, cy + r * 0.7f)
                    }
                    drawPath(p, color = TerracottaBadge)
                }
            }
        }
    })
}

@Composable
fun CardDecorationCanvas(modifier: Modifier = Modifier) {
    Spacer(modifier = modifier.drawWithCache {
        onDrawBehind {
            val w = size.width
            val h = size.height

            // Delicate inner double border line
            drawRoundRect(
                color = ParchmentBorder.copy(alpha = 0.55f),
                topLeft = Offset(4.dp.toPx(), 4.dp.toPx()),
                size = Size(w - 8.dp.toPx(), h - 8.dp.toPx()),
                cornerRadius = CornerRadius(16.dp.toPx()),
                style = Stroke(width = 1.dp.toPx())
            )

            // Corner botanical leaf accents
            drawCornerLeaf(Offset(12.dp.toPx(), 12.dp.toPx()), scaleX = 1f, scaleY = 1f)
            drawCornerLeaf(Offset(w - 12.dp.toPx(), 12.dp.toPx()), scaleX = -1f, scaleY = 1f)
            drawCornerLeaf(Offset(12.dp.toPx(), h - 12.dp.toPx()), scaleX = 1f, scaleY = -1f)
            drawCornerLeaf(Offset(w - 12.dp.toPx(), h - 12.dp.toPx()), scaleX = -1f, scaleY = -1f)
        }
    })
}

fun DrawScope.drawCornerLeaf(origin: Offset, scaleX: Float, scaleY: Float) {
    val leafColor = LeafGreenMedium.copy(alpha = 0.45f)
    val path = Path().apply {
        moveTo(origin.x, origin.y)
        cubicTo(
            origin.x + 14f * scaleX, origin.y + 3f * scaleY,
            origin.x + 22f * scaleX, origin.y + 12f * scaleY,
            origin.x + 24f * scaleX, origin.y + 24f * scaleY
        )
        cubicTo(
            origin.x + 12f * scaleX, origin.y + 22f * scaleY,
            origin.x + 3f * scaleX, origin.y + 14f * scaleY,
            origin.x, origin.y
        )
    }
    drawPath(path, color = leafColor)
}

@Composable
fun BotanicalBackgroundCanvas(modifier: Modifier = Modifier) {
    Spacer(modifier = modifier.drawWithCache {
        onDrawBehind {
            val w = size.width
            val h = size.height

            // Soft bokeh glowing light circles in background
            drawCircle(
                color = Color(0xFFD8EADA).copy(alpha = 0.14f),
                radius = w * 0.45f,
                center = Offset(w * 0.15f, h * 0.12f)
            )
            drawCircle(
                color = Color(0xFFFFF6D8).copy(alpha = 0.18f),
                radius = w * 0.5f,
                center = Offset(w * 0.85f, h * 0.18f)
            )
            drawCircle(
                color = Color(0xFF98B8A0).copy(alpha = 0.16f),
                radius = w * 0.55f,
                center = Offset(w * 0.5f, h * 0.88f)
            )

            // Draw lush botanical foliage leaves framing top edge (leaves hanging downwards)
            drawBotanicalFoliageTop(this, w)

            // Draw bottom corner foliage framing bottom edge
            drawBotanicalFoliageBottom(this, w, h)
        }
    })
}

fun drawBotanicalFoliageTop(drawScope: DrawScope, w: Float) {
    with(drawScope) {
        // Left top foliage cluster
        for (i in 0..8) {
            val leafLen = (w * 0.15f) + (i % 3) * 20f
            val startX = (i * (w * 0.05f))
            val startY = -10f

            val path = Path().apply {
                moveTo(startX, startY)
                quadraticTo(
                    startX + (leafLen * 0.5f), startY + (leafLen * 0.8f),
                    startX + (leafLen * 0.3f), startY + leafLen * 1.4f
                )
                quadraticTo(
                    startX - (leafLen * 0.2f), startY + (leafLen * 0.9f),
                    startX, startY
                )
            }
            drawPath(path, color = FoliageTopColors[i % FoliageTopColors.size])
        }

        // Right top foliage cluster
        for (i in 0..8) {
            val leafLen = (w * 0.15f) + (i % 3) * 20f
            val startX = w - (i * (w * 0.05f))
            val startY = -10f

            val path = Path().apply {
                moveTo(startX, startY)
                quadraticTo(
                    startX - (leafLen * 0.5f), startY + (leafLen * 0.8f),
                    startX - (leafLen * 0.3f), startY + leafLen * 1.4f
                )
                quadraticTo(
                    startX + (leafLen * 0.2f), startY + (leafLen * 0.9f),
                    startX, startY
                )
            }
            drawPath(path, color = FoliageTopColors[(i + 1) % FoliageTopColors.size])
        }
    }
}

fun drawBotanicalFoliageBottom(drawScope: DrawScope, w: Float, h: Float) {
    with(drawScope) {
        // Left bottom foliage cluster
        for (i in 0..6) {
            val leafLen = (w * 0.18f) + (i % 3) * 25f
            val startX = (i * (w * 0.06f))
            val startY = h + 10f

            val path = Path().apply {
                moveTo(startX, startY)
                quadraticTo(
                    startX + (leafLen * 0.4f), startY - (leafLen * 0.8f),
                    startX + (leafLen * 0.2f), startY - leafLen * 1.3f
                )
                quadraticTo(
                    startX - (leafLen * 0.3f), startY - (leafLen * 0.7f),
                    startX, startY
                )
            }
            drawPath(path, color = FoliageBottomColors[i % FoliageBottomColors.size])
        }

        // Right bottom foliage cluster
        for (i in 0..6) {
            val leafLen = (w * 0.18f) + (i % 3) * 25f
            val startX = w - (i * (w * 0.06f))
            val startY = h + 10f

            val path = Path().apply {
                moveTo(startX, startY)
                quadraticTo(
                    startX - (leafLen * 0.4f), startY - (leafLen * 0.8f),
                    startX - (leafLen * 0.2f), startY - leafLen * 1.3f
                )
                quadraticTo(
                    startX + (leafLen * 0.3f), startY - (leafLen * 0.7f),
                    startX, startY
                )
            }
            drawPath(path, color = FoliageBottomColors[(i + 1) % FoliageBottomColors.size])
        }
    }
}

@Preview(widthDp = 360, heightDp = 800, showBackground = true)
@Composable
fun LockScreenWallpaperPreview() {
    LockScreenWallpaper()
}