package com.nuvio.tv.ui.theme.foxflix

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FocusableLiquidGlassPosterCard(
    title: String,
    posterRes: Int,
    modifier: Modifier = Modifier
) {
    val colors = FoxFlixThemes.LiquidGlass
    var isFocused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (isFocused) 1.07f else 1f, label = "scale")

    Column(
        modifier = modifier
            .width(160.dp)
            .onFocusChanged { isFocused = it.isFocused }
            .focusable()
            .scale(scale)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(colors.glassBrush())
                .border(
                    width = if (isFocused) 2.5.dp else 1.dp,
                    brush = Brush.linearGradient(
                        colors = listOf(
                            if (isFocused) colors.gold else colors.gold.copy(alpha = 0.4f),
                            if (isFocused) colors.primary else colors.primary.copy(alpha = 0.15f)
                        )
                    ),
                    shape = RoundedCornerShape(18.dp)
                )
        ) {
            Image(
                painter = painterResource(posterRes),
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp))
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = title,
            color = if (isFocused) colors.gold else colors.textPrimary,
            fontSize = 15.sp,
            fontWeight = if (isFocused) FontWeight.SemiBold else FontWeight.Medium,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun FocusableCinematicPosterCard(
    title: String,
    posterRes: Int,
    modifier: Modifier = Modifier
) {
    val colors = FoxFlixThemes.CinematicHome
    var isFocused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (isFocused) 1.06f else 1f, label = "scale")

    Column(
        modifier = modifier
            .width(160.dp)
            .onFocusChanged { isFocused = it.isFocused }
            .focusable()
            .scale(scale)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(colors.surface)
                .border(
                    width = if (isFocused) 3.dp else 0.dp,
                    color = if (isFocused) colors.gold else colors.background,
                    shape = RoundedCornerShape(10.dp)
                )
        ) {
            Image(
                painter = painterResource(posterRes),
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = title,
            color = if (isFocused) colors.gold else colors.textPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}
