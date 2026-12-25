package com.nuvio.tv.ui.theme.foxflix

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ModernStreamingHero(
    title: String,
    description: String,
    backdropRes: Int,
    modifier: Modifier = Modifier
) {
    val colors = FoxFlixThemes.ModernStreaming

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(420.dp)
            .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
    ) {
        Image(
            painter = painterResource(backdropRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth()
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, colors.background)
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(32.dp)
        ) {
            Text(
                text = title,
                color = colors.textPrimary,
                fontSize = 42.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = description,
                color = colors.textSecondary,
                fontSize = 16.sp,
                maxLines = 2
            )
        }
    }
}

@Composable
fun CinematicHero(
    title: String,
    description: String,
    backdropRes: Int,
    modifier: Modifier = Modifier
) {
    val colors = FoxFlixThemes.CinematicHome

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(480.dp)
    ) {
        Image(
            painter = painterResource(backdropRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth()
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, colors.background)
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(40.dp)
        ) {
            Text(
                text = title,
                color = colors.textPrimary,
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = description,
                color = colors.textSecondary,
                fontSize = 18.sp,
                maxLines = 2
            )
        }
    }
}

@Composable
fun LiquidGlassHero(
    title: String,
    description: String,
    backdropRes: Int,
    modifier: Modifier = Modifier
) {
    val colors = FoxFlixThemes.LiquidGlass

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(400.dp)
            .padding(16.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(colors.glassBrush())
    ) {
        Image(
            painter = painterResource(backdropRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(28.dp)
                .background(colors.glassBackground.copy(alpha = 0.7f), RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {
            Text(
                text = title,
                color = colors.textPrimary,
                fontSize = 36.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = description,
                color = colors.textSecondary,
                fontSize = 15.sp,
                maxLines = 2
            )
        }
    }
}
