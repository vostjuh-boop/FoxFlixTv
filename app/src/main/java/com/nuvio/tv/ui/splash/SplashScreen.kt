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

private val Night = Color(0xFF07101C)
private val Orange = Color(0xFFF47721)
private val Silver = Color(0xFFF2F0EC)

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val progress = remember { Animatable(0f) }
    val textMeasurer = rememberTextMeasurer()

    LaunchedEffect(Unit) {
        progress.animateTo(
            1f,
            animationSpec = tween(durationMillis = 1250, easing = FastOutSlowInEasing)
        )
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF111B2B), Night, Color(0xFF03050A))
                )
            )
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val p = progress.value
            val w = size.width
            val h = size.height

            // Warm moon and distant cinematic mountain layers.
            drawCircle(
                color = Color(0xFFFFB56B).copy(alpha = 0.88f),
                radius = h * 0.19f,
                center = Offset(w * 0.77f, h * 0.35f)
            )
            drawMountain(
                listOf(
                    Offset(0f, h * 0.72f), Offset(w * 0.16f, h * 0.40f),
                    Offset(w * 0.29f, h * 0.59f), Offset(w * 0.48f, h * 0.32f),
                    Offset(w * 0.68f, h * 0.64f), Offset(w * 0.84f, h * 0.43f),
                    Offset(w, h * 0.68f)
                ),
                h,
                Color(0xFF172335)
            )
            drawMountain(
                listOf(
                    Offset(0f, h * 0.82f), Offset(w * 0.20f, h * 0.57f),
                    Offset(w * 0.38f, h * 0.75f), Offset(w * 0.59f, h * 0.51f),
                    Offset(w * 0.78f, h * 0.77f), Offset(w, h * 0.58f)
                ),
                h,
                Color(0xFF0D1726)
            )
            drawRect(
                brush = Brush.verticalGradient(
                    listOf(Color.Transparent, Color(0xDD03070D)),
                    startY = h * 0.78f,
                    endY = h
                ),
                topLeft = Offset(0f, h * 0.78f),
                size = androidx.compose.ui.geometry.Size(w, h * 0.22f)
            )

            // A restrained fox silhouette on the ridge.
            val foxX = w * 0.27f
            val foxY = h * 0.70f
            val foxScale = (h / 900f).coerceIn(0.55f, 1.15f)
            val fox = Path().apply {
                moveTo(foxX - 42f * foxScale, foxY)
                lineTo(foxX - 35f * foxScale, foxY - 58f * foxScale)
                lineTo(foxX - 10f * foxScale, foxY - 38f * foxScale)
                lineTo(foxX + 8f * foxScale, foxY - 62f * foxScale)
                lineTo(foxX + 35f * foxScale, foxY - 42f * foxScale)
                lineTo(foxX + 50f * foxScale, foxY - 8f * foxScale)
                lineTo(foxX + 34f * foxScale, foxY + 2f * foxScale)
                lineTo(foxX + 18f * foxScale, foxY - 9f * foxScale)
                lineTo(foxX - 4f * foxScale, foxY + 4f * foxScale)
                close()
            }
            drawPath(fox, Color(0xFF05080E))

            // The wordmark arrives with a short, elegant fade and scale.
            val logoAlpha = p.coerceIn(0f, 1f)
            val logo = textMeasurer.measure(
                "FoxFlix",
                TextStyle(
                    fontSize = (h * 0.105f).coerceIn(38f, 82f).sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    color = Silver.copy(alpha = logoAlpha)
                )
            )
            val logoX = w * 0.43f
            val logoY = h * 0.43f - logo.size.height / 2f
            drawText(
                textMeasurer,
                "FoxFlix",
                topLeft = Offset(logoX + 1.5f, logoY + 2f),
                style = TextStyle(
                    fontSize = (h * 0.105f).coerceIn(38f, 82f).sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    color = Orange.copy(alpha = logoAlpha * 0.75f)
                )
            )
            drawText(
                textMeasurer,
                "FoxFlix",
                topLeft = Offset(logoX, logoY),
                style = TextStyle(
                    fontSize = (h * 0.105f).coerceIn(38f, 82f).sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    color = Silver.copy(alpha = logoAlpha)
                )
            )
        }
    }
}

private fun DrawScope.drawMountain(points: List<Offset>, height: Float, color: Color) {
    val path = Path().apply {
        moveTo(points.first().x, points.first().y)
        points.drop(1).forEach { lineTo(it.x, it.y) }
        lineTo(size.width, height)
        lineTo(0f, height)
        close()
    }
    drawPath(path, color)
}
