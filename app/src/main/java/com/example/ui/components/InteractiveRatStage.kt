package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.model.RatMood
import com.example.model.RatVariety
import com.example.model.ReactionEvent
import com.example.model.ReactionKind
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun InteractiveRatStage(
    variety: RatVariety,
    mood: RatMood,
    lastReaction: ReactionEvent?,
    onBoopNose: () -> Unit,
    onScritchEars: () -> Unit,
    onTickleBelly: () -> Unit,
    modifier: Modifier = Modifier
) {
    val haptics = LocalHapticFeedback.current
    var bounceTrigger by remember { mutableStateOf(false) }

    LaunchedEffect(lastReaction?.id) {
        if (lastReaction != null) {
            bounceTrigger = true
            delay(220)
            bounceTrigger = false
        }
    }

    val infinite = rememberInfiniteTransition(label = "rat_idle")
    val breath by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "breath"
    )
    val tailPhase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (mood == RatMood.POPCORNING || mood == RatMood.BRUXING) 900 else 2600,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "tail"
    )
    val whiskerJitter by infinite.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(380, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "whiskers"
    )

    val popScale by animateFloatAsState(
        targetValue = when {
            bounceTrigger -> 1.09f
            mood == RatMood.POPCORNING -> 1.05f
            else -> 1f
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "pop_scale"
    )

    val verticalOffsetFactor by animateFloatAsState(
        targetValue = when {
            bounceTrigger && mood == RatMood.POPCORNING -> -0.07f
            bounceTrigger -> -0.03f
            mood == RatMood.NAPPING -> 0.04f
            else -> 0f
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "hop_offset"
    )

    val stageBgTop = MaterialTheme.colorScheme.surfaceContainerLow
    val stageBgBottom = MaterialTheme.colorScheme.surfaceContainer
    val nestRingColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
    val outlineStrokeColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
    val treatAccentColor = MaterialTheme.colorScheme.tertiary

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(272.dp)
            .testTag("interactive_rat_stage")
            .semantics {
                contentDescription = "Interactive ${variety.displayName} rat currently ${mood.label}"
            }
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(variety) {
                    detectTapGestures { offset ->
                        val w = size.width.toFloat()
                        val h = size.height.toFloat()
                        val cx = w * 0.5f
                        val cy = h * 0.54f
                        val nosePos = Offset(cx + w * 0.14f, cy + h * 0.02f)
                        val earPos = Offset(cx - w * 0.01f, cy - h * 0.22f)

                        val distToNose = (offset - nosePos).getDistance()
                        val distToEars = (offset - earPos).getDistance()

                        haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                        when {
                            distToNose < w * 0.12f -> onBoopNose()
                            distToEars < w * 0.16f || offset.y < cy - h * 0.10f -> onScritchEars()
                            else -> onTickleBelly()
                        }
                    }
                }
        ) {
            val w = size.width
            val h = size.height

            // Soft sunlit meadow backdrop inside stage
            drawRoundRect(
                brush = Brush.verticalGradient(listOf(stageBgTop, stageBgBottom)),
                cornerRadius = CornerRadius(28.dp.toPx(), 28.dp.toPx())
            )

            // Cozy woven nest pad
            val nestWidth = w * 0.68f
            val nestHeight = h * 0.26f
            drawOval(
                color = nestRingColor,
                topLeft = Offset((w - nestWidth) / 2f, h * 0.64f),
                size = Size(nestWidth, nestHeight)
            )
            drawOval(
                color = outlineStrokeColor,
                topLeft = Offset((w - nestWidth) / 2f, h * 0.64f),
                size = Size(nestWidth, nestHeight),
                style = Stroke(width = 2.dp.toPx())
            )

            val baseCenter = Offset(
                x = w * 0.50f,
                y = h * (0.55f + verticalOffsetFactor)
            )
            val unit = minOf(w, h) * 0.42f * popScale

            drawRatIllustration(
                center = baseCenter,
                unit = unit,
                variety = variety,
                mood = mood,
                breath = breath,
                tailPhase = tailPhase,
                whiskerJitter = whiskerJitter,
                treatAccentColor = treatAccentColor
            )
        }

        // Floating reaction pill
        AnimatedContent(
            targetState = lastReaction,
            transitionSpec = {
                (fadeIn(tween(180)) + scaleIn(initialScale = 0.78f)) togetherWith fadeOut(tween(200))
            },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp),
            label = "reaction_badge"
        ) { reaction ->
            if (reaction != null) {
                val containerColor = when (reaction.kind) {
                    ReactionKind.BOOP -> MaterialTheme.colorScheme.primaryContainer
                    ReactionKind.HEART -> MaterialTheme.colorScheme.primaryContainer
                    ReactionKind.TREAT -> MaterialTheme.colorScheme.tertiaryContainer
                    ReactionKind.SPARKLE -> MaterialTheme.colorScheme.secondaryContainer
                    ReactionKind.ZZZ -> MaterialTheme.colorScheme.surfaceContainerHighest
                }
                val textColor = when (reaction.kind) {
                    ReactionKind.BOOP, ReactionKind.HEART -> MaterialTheme.colorScheme.onPrimaryContainer
                    ReactionKind.TREAT -> MaterialTheme.colorScheme.onTertiaryContainer
                    ReactionKind.SPARKLE -> MaterialTheme.colorScheme.onSecondaryContainer
                    ReactionKind.ZZZ -> MaterialTheme.colorScheme.onSurface
                }
                Surface(
                    color = containerColor,
                    shape = RoundedCornerShape(50),
                    tonalElevation = 2.dp
                ) {
                    Text(
                        text = reaction.label,
                        style = MaterialTheme.typography.labelLarge,
                        color = textColor,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

private fun DrawScope.drawRatIllustration(
    center: Offset,
    unit: Float,
    variety: RatVariety,
    mood: RatMood,
    breath: Float,
    tailPhase: Float,
    whiskerJitter: Float,
    treatAccentColor: Color
) {
    val breathScaleY = 1f + (breath * 0.03f)
    val tailWagAmp = if (mood == RatMood.POPCORNING || mood == RatMood.BRUXING) 0.16f else 0.07f

    // 1. Sinuous pink tail curling from rear left
    val tailStart = Offset(center.x - unit * 0.78f, center.y + unit * 0.36f)
    val tailPath = Path().apply {
        moveTo(tailStart.x, tailStart.y)
        val wave1 = sin(tailPhase) * unit * tailWagAmp
        val wave2 = cos(tailPhase) * unit * tailWagAmp
        cubicTo(
            tailStart.x - unit * 0.55f,
            tailStart.y + unit * 0.25f + wave1,
            tailStart.x - unit * 0.85f,
            tailStart.y - unit * 0.38f + wave2,
            tailStart.x - unit * 0.48f,
            tailStart.y - unit * 0.62f + wave1
        )
    }
    drawPath(
        path = tailPath,
        color = Color(0xFFE7A2A0),
        style = Stroke(width = unit * 0.095f, cap = StrokeCap.Round)
    )

    // 2. Plump body oval
    val bodyW = unit * 1.65f
    val bodyH = unit * 1.05f * breathScaleY
    val bodyTopLeft = Offset(center.x - bodyW * 0.58f, center.y - bodyH * 0.35f)
    drawOval(
        color = variety.primaryFurColor,
        topLeft = bodyTopLeft,
        size = Size(bodyW, bodyH)
    )

    // Berkshire white belly highlight
    if (variety == RatVariety.BERKSHIRE) {
        drawOval(
            color = variety.secondaryFurColor,
            topLeft = Offset(center.x - bodyW * 0.36f, center.y + bodyH * 0.18f),
            size = Size(bodyW * 0.78f, bodyH * 0.45f)
        )
    }

    // Hooded dorsal stripe & shoulder cowl
    if (variety.hasHoodPattern) {
        drawOval(
            color = variety.secondaryFurColor,
            topLeft = Offset(center.x - bodyW * 0.50f, center.y - bodyH * 0.26f),
            size = Size(bodyW * 0.58f, bodyH * 0.24f)
        )
        drawOval(
            color = variety.secondaryFurColor,
            topLeft = Offset(center.x - bodyW * 0.15f, center.y - bodyH * 0.34f),
            size = Size(bodyW * 0.55f, bodyH * 0.85f)
        )
    }

    // Subtle body outline for crisp contrast on cream surface
    drawOval(
        color = Color(0x28382B24),
        topLeft = bodyTopLeft,
        size = Size(bodyW, bodyH),
        style = Stroke(width = 1.5.dp.toPx())
    )

    // 3. Back foot & tiny pink front paws
    drawOval(
        color = Color(0xFFEDC2BE),
        topLeft = Offset(center.x - unit * 0.56f, center.y + unit * 0.55f),
        size = Size(unit * 0.38f, unit * 0.16f)
    )

    // Head anchor
    val headShiftY = if (mood == RatMood.NAPPING) unit * 0.12f else 0f
    val headCenter = Offset(center.x + unit * 0.38f, center.y - unit * 0.16f + headShiftY)

    // 4. Far ear (back)
    val earSpreadX = if (variety.isDumboEars) unit * 0.22f else unit * 0.08f
    val earDropY = if (variety.isDumboEars) unit * 0.06f else -unit * 0.32f
    val earRadius = if (variety.isDumboEars) unit * 0.28f else unit * 0.22f
    val earOuterColor = if (variety.hasHoodPattern || variety.hasPointedSnout) {
        variety.secondaryFurColor
    } else {
        variety.primaryFurColor
    }

    drawEar(
        center = Offset(headCenter.x + earSpreadX * 0.5f, headCenter.y + earDropY - unit * 0.08f),
        radius = earRadius * 0.92f,
        outerColor = earOuterColor,
        innerColor = variety.earInnerColor
    )

    // 5. Head & Snout
    val headPath = Path().apply {
        moveTo(headCenter.x - unit * 0.35f, headCenter.y - unit * 0.32f)
        cubicTo(
            headCenter.x + unit * 0.10f, headCenter.y - unit * 0.45f,
            headCenter.x + unit * 0.62f, headCenter.y - unit * 0.15f,
            headCenter.x + unit * 0.72f, headCenter.y + unit * 0.12f
        )
        cubicTo(
            headCenter.x + unit * 0.55f, headCenter.y + unit * 0.36f,
            headCenter.x - unit * 0.10f, headCenter.y + unit * 0.40f,
            headCenter.x - unit * 0.38f, headCenter.y + unit * 0.20f
        )
        close()
    }
    val headFurColor = if (variety.hasHoodPattern) variety.secondaryFurColor else variety.primaryFurColor
    drawPath(path = headPath, color = headFurColor)

    // Siamese toasted snout point
    if (variety.hasPointedSnout) {
        drawOval(
            color = variety.secondaryFurColor.copy(alpha = 0.78f),
            topLeft = Offset(headCenter.x + unit * 0.28f, headCenter.y - unit * 0.06f),
            size = Size(unit * 0.44f, unit * 0.30f)
        )
    }

    // 6. Near ear (front)
    val earWiggle = if (mood == RatMood.BOOPED || mood == RatMood.BRUXING) whiskerJitter * 6f else 0f
    rotate(
        degrees = earWiggle,
        pivot = Offset(headCenter.x - earSpreadX, headCenter.y + earDropY)
    ) {
        drawEar(
            center = Offset(headCenter.x - earSpreadX, headCenter.y + earDropY),
            radius = earRadius,
            outerColor = earOuterColor,
            innerColor = variety.earInnerColor
        )
    }

    // 7. Expressive Eye
    val eyePos = Offset(headCenter.x + unit * 0.16f, headCenter.y - unit * 0.04f)
    when (mood) {
        RatMood.BRUXING, RatMood.NAPPING -> {
            // Happy closed crescent arc
            drawArc(
                color = variety.eyeColor,
                startAngle = 195f,
                sweepAngle = 150f,
                useCenter = false,
                topLeft = Offset(eyePos.x - unit * 0.09f, eyePos.y - unit * 0.06f),
                size = Size(unit * 0.18f, unit * 0.12f),
                style = Stroke(width = 2.6.dp.toPx(), cap = StrokeCap.Round)
            )
            if (mood == RatMood.BRUXING) {
                // Cute cheek blush
                drawCircle(
                    color = Color(0x66E67E73),
                    radius = unit * 0.09f,
                    center = Offset(eyePos.x - unit * 0.03f, eyePos.y + unit * 0.13f)
                )
            }
        }
        else -> {
            val eyeRadius = if (mood == RatMood.BOOPED) unit * 0.095f else unit * 0.085f
            drawCircle(color = variety.eyeColor, radius = eyeRadius, center = eyePos)
            drawCircle(
                color = Color.White,
                radius = eyeRadius * 0.34f,
                center = Offset(eyePos.x + eyeRadius * 0.28f, eyePos.y - eyeRadius * 0.28f)
            )
        }
    }

    // 8. Rosy Nose
    val noseRadius = if (mood == RatMood.BOOPED) unit * 0.095f else unit * 0.072f
    val noseCenter = Offset(headCenter.x + unit * 0.70f, headCenter.y + unit * 0.10f + whiskerJitter * 1.5f)
    if (mood == RatMood.BOOPED) {
        drawCircle(
            color = variety.noseColor.copy(alpha = 0.28f),
            radius = noseRadius * 2.1f,
            center = noseCenter
        )
    }
    drawCircle(color = variety.noseColor, radius = noseRadius, center = noseCenter)

    // 9. Whiskers (straight or curly for Rex!)
    val whiskerColor = Color(0xFF473B35).copy(alpha = 0.7f)
    val whiskerAngles = listOf(-0.28f, 0.02f, 0.30f)
    whiskerAngles.forEachIndexed { idx, baseAngle ->
        val angle = baseAngle + whiskerJitter * 0.05f * (idx + 1)
        val start = Offset(noseCenter.x - unit * 0.06f, noseCenter.y + unit * 0.03f)
        val len = unit * 0.48f
        val end = Offset(start.x + cos(angle) * len, start.y + sin(angle) * len)
        if (variety.isCurlyWhiskers) {
            val ctrl = Offset(
                (start.x + end.x) / 2f,
                (start.y + end.y) / 2f - unit * 0.10f
            )
            val curlyPath = Path().apply {
                moveTo(start.x, start.y)
                quadraticTo(ctrl.x, ctrl.y, end.x, end.y)
            }
            drawPath(curlyPath, color = whiskerColor, style = Stroke(width = 1.4.dp.toPx(), cap = StrokeCap.Round))
        } else {
            drawLine(
                color = whiskerColor,
                start = start,
                end = end,
                strokeWidth = 1.3.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
    }

    // 10. Front paws + optional held treat
    val pawPos = Offset(center.x + unit * 0.56f, center.y + unit * 0.42f)
    drawOval(
        color = Color(0xFFF3C6C2),
        topLeft = Offset(pawPos.x - unit * 0.12f, pawPos.y),
        size = Size(unit * 0.22f, unit * 0.13f)
    )
    if (mood == RatMood.MUNCHING) {
        drawCircle(
            color = treatAccentColor,
            radius = unit * 0.10f,
            center = Offset(pawPos.x + unit * 0.14f, pawPos.y - unit * 0.06f)
        )
        drawCircle(
            color = Color(0xFFF3C6C2),
            radius = unit * 0.065f,
            center = Offset(pawPos.x + unit * 0.08f, pawPos.y - unit * 0.02f)
        )
    }
}

private fun DrawScope.drawEar(
    center: Offset,
    radius: Float,
    outerColor: Color,
    innerColor: Color
) {
    drawCircle(color = outerColor, radius = radius, center = center)
    drawCircle(color = innerColor, radius = radius * 0.62f, center = Offset(center.x + radius * 0.06f, center.y + radius * 0.06f))
}
