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

// FoxFlix brand colors (match with arc_brand.xml)
private val FoxFlixPrimary = Color(0xFFE85D04)
private val FoxFlixGold = Color(0xFFFFBA08)
private val FoxFlixDark = Color(0xFF03050A)
private val FoxFlixSurface = Color(0xFF0A0E17)

@Composable
fun SplashScreen(
    onFinished: () -> Unit
) {
    val textMeasurer = rememberTextMeasurer()
    val progress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 2800,
                easing = FastOutSlowInEasing
            )
        )
        delay(400)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(FoxFlixDark, FoxFlixSurface, FoxFlixDark)
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val p = progress.value
            drawFoxWalking(p)
            drawFoxFlixText(p, textMeasurer)
        }
    }
}

private fun DrawScope.drawFoxWalking(progress: Float) {
    val centerY = size.height * 0.48f
    val startX = size.width * 0.08f
    val endX = size.width * 0.62f
    val currentX = startX + (endX - startX) * progress

    // Soft glow trail
    if (progress > 0.05f) {
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    FoxFlixPrimary.copy(alpha = 0.25f * progress),
                    Color.Transparent
                ),
                center = Offset(currentX - 40f, centerY),
                radius = 180f
            ),
            radius = 180f,
            center = Offset(currentX - 40f, centerY)
        )
    }

    // Simple elegant fox silhouette (stylized)
    val foxPath = Path().apply {
        val s = 90f
        moveTo(currentX, centerY - s * 0.3f)
        cubicTo(
            currentX + s * 0.4f, centerY - s * 0.7f,
            currentX + s * 0.9f, centerY - s * 0.2f,
            currentX + s * 0.6f, centerY + s * 0.15f
        )
        cubicTo(
            currentX + s * 0.3f, centerY + s * 0.4f,
            currentX - s * 0.2f, centerY + s * 0.35f,
            currentX - s * 0.35f, centerY + s * 0.1f
        )
        close()
    }

    drawPath(
        path = foxPath,
        brush = Brush.linearGradient(
            colors = listOf(FoxFlixPrimary, FoxFlixGold),
            start = Offset(currentX - 50f, centerY),
            end = Offset(currentX + 70f, centerY)
        )
    )

    // Small ear accent
    val earPath = Path().apply {
        moveTo(currentX + 20f, centerY - 55f)
        lineTo(currentX + 48f, centerY - 95f)
        lineTo(currentX + 55f, centerY - 50f)
        close()
    }
    drawPath(earPath, color = FoxFlixGold.copy(alpha = 0.85f))
}

private fun DrawScope.drawFoxFlixText(progress: Float, textMeasurer: androidx.compose.ui.text.TextMeasurer) {
    if (progress < 0.45f) return

    val textAlpha = ((progress - 0.45f) / 0.4f).coerceIn(0f, 1f)
    val text = "FoxFlix"
    val style = TextStyle(
        fontSize = 72.sp,
        fontWeight = FontWeight.Medium,
        color = Color.White.copy(alpha = textAlpha)
    )

    val measured = textMeasurer.measure(text, style)
    val textX = size.width * 0.68f
    val textY = size.height * 0.42f - measured.size.height / 2f

    // Subtle gold glow behind text
    drawText(
        textMeasurer = textMeasurer,
        text = text,
        style = style.copy(color = FoxFlixGold.copy(alpha = textAlpha * 0.35f)),
        topLeft = Offset(textX + 2f, textY + 2f)
    )

    drawText(
        textMeasurer = textMeasurer,
        text = text,
        style = style,
        topLeft = Offset(textX, textY)
    )
}
