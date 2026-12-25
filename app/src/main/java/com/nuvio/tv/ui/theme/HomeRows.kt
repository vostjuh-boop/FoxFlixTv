package com.nuvio.tv.ui.theme.foxflix

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class PosterItem(
    val title: String,
    val posterRes: Int
)

@Composable
fun ModernStreamingHomeRow(
    title: String,
    items: List<PosterItem>,
    modifier: Modifier = Modifier
) {
    val colors = FoxFlixThemes.ModernStreaming

    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            color = colors.textPrimary,
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(items) { item ->
                ModernStreamingPosterCard(
                    title = item.title,
                    posterRes = item.posterRes
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun LiquidGlassHomeRow(
    title: String,
    items: List<PosterItem>,
    modifier: Modifier = Modifier
) {
    val colors = FoxFlixThemes.LiquidGlass

    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            color = colors.textPrimary,
            fontSize = 22.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            items(items) { item ->
                LiquidGlassPosterCard(
                    title = item.title,
                    posterRes = item.posterRes
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun CinematicHomeRow(
    title: String,
    items: List<PosterItem>,
    modifier: Modifier = Modifier
) {
    val colors = FoxFlixThemes.CinematicHome

    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            color = colors.textPrimary,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 14.dp)
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            items(items) { item ->
                CinematicPosterCard(
                    title = item.title,
                    posterRes = item.posterRes
                )
            }
        }
        Spacer(modifier = Modifier.height(28.dp))
    }
}
