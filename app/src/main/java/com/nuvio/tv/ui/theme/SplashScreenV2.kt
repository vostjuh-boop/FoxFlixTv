package com.nuvio.tv.ui.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

private val FoxFlixPrimary = Color(0xFFE85D04)
private val FoxFlixGold = Color(0xFFFFBA08)
private val FoxFlixDark = Color(0xFF03050A)

@Composable
fun SplashScreenV2(
    onFinished: () -> Unit
) {
    val textMeasurer = rememberTextMeasurer()
    val progress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 3200, easing = FastOutSlowInEasing)
        )
        delay(500)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(FoxFlixDark, Color(0xFF0A0E17), FoxFlixDark)
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val p = progress.value
            drawFoxWalkingV2(p)
            drawFoxFlixTextV2(p, textMeasurer)
        }
    }
}

private fun DrawScope.drawFoxWalkingV2(progress: Float) {
    val centerY = size.height * 0.46f
    val startX = size.width * 0.06f
    val endX = size.width * 0.58f
    val currentX = startX + (endX - startX) * progress

    // Glow trail
    if (progress > 0.04f) {
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    FoxFlixPrimary.copy(alpha = 0.28f * progress),
                    Color.Transparent
                ),
                center = Offset(currentX - 50f, centerY),
                radius = 200f
            ),
            radius = 200f,
            center = Offset(currentX - 50f, centerY)
        )
    }

    // Improved fox silhouette
    val s = 100f
    val foxPath = Path().apply {
        moveTo(currentX, centerY - s * 0.25f)
        // Head
        cubicTo(
            currentX + s * 0.35f, centerY - s * 0.75f,
            currentX + s * 0.85f, centerY - s * 0.15f,
            currentX + s * 0.55f, centerY + s * 0.2f
        )
        // Body
        cubicTo(
            currentX + s * 0.25f, centerY + s * 0.45f,
            currentX - s * 0.15f, centerY + s * 0.4f,
            currentX - s * 0.4f, centerY + s * 0.08f
        )
        close()
    }

    drawPath(
        path = foxPath,
        brush = Brush.linearGradient(
            colors = listOf(FoxFlixPrimary, FoxFlixGold),
            start = Offset(currentX - 60f, centerY),
            end = Offset(currentX + 80f, centerY)
        )
    )

    // Ears
    val leftEar = Path().apply {
        moveTo(currentX + 15f, centerY - 50f)
        lineTo(currentX + 38f, centerY - 105f)
        lineTo(currentX + 52f, centerY - 45f)
        close()
    }
    val rightEar = Path().apply {
        moveTo(currentX + 55f, centerY - 48f)
        lineTo(currentX + 78f, centerY - 100f)
        lineTo(currentX + 85f, centerY - 42f)
        close()
    }
    drawPath(leftEar, color = FoxFlixGold.copy(alpha = 0.9f))
    drawPath(rightEar, color = FoxFlixPrimary.copy(alpha = 0.85f))
}

private fun DrawScope.drawFoxFlixTextV2(progress: Float, textMeasurer: androidx.compose.ui.text.TextMeasurer) {
    if (progress < 0.42f) return

    val textAlpha = ((progress - 0.42f) / 0.45f).coerceIn(0f, 1f)
    val text = "FoxFlix"
    val style = TextStyle(
        fontSize = 78.sp,
        fontWeight = FontWeight.Medium,
        color = Color.White.copy(alpha = textAlpha)
    )

    val measured = textMeasurer.measure(text, style)
    val textX = size.width * 0.66f
    val textY = size.height * 0.40f - measured.size.height / 2f

    // Glow
    drawText(
        textMeasurer = textMeasurer,
        text = text,
        style = style.copy(color = FoxFlixGold.copy(alpha = textAlpha * 0.4f)),
        topLeft = Offset(textX + 3f, textY + 3f)
    )
    drawText(
        textMeasurer = textMeasurer,
        text = text,
        style = style,
        topLeft = Offset(textX, textY)
    )
}
