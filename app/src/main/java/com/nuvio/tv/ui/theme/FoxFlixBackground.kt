package com.nuvio.tv.ui.theme.foxflix

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

@Composable
fun FoxFlixBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val colors = FoxFlix.colors

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        colors.background,
                        colors.surface,
                        colors.background
                    )
                )
            )
    ) {
        content()
    }
}

@Composable
fun FoxFlixSurface(
    modifier: Modifier = Modifier,
    elevated: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = FoxFlix.colors
    val bg = if (elevated) colors.surfaceElevated else colors.surface

    Box(
        modifier = modifier.background(bg)
    ) {
        content()
    }
}
