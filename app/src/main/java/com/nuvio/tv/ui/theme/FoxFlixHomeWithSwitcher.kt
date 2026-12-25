package com.nuvio.tv.ui.theme.foxflix

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FoxFlixHomeWithSwitcher(
    modifier: Modifier = Modifier
) {
    var currentTheme by remember { mutableStateOf(FoxFlixTheme.MODERN_STREAMING) }

    val exampleItems = listOf(
        PosterItem("Inception", android.R.drawable.ic_menu_gallery),
        PosterItem("Interstellar", android.R.drawable.ic_menu_gallery),
        PosterItem("Dune", android.R.drawable.ic_menu_gallery),
        PosterItem("The Matrix", android.R.drawable.ic_menu_gallery)
    )

    FoxFlixThemeProvider(theme = currentTheme) {
        FoxFlixBackground {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                // Theme switcher at the top
                FoxFlixThemeSwitcher(
                    currentTheme = currentTheme,
                    onThemeSelected = { currentTheme = it },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                )

                // Hero based on current theme
                when (currentTheme) {
                    FoxFlixTheme.MODERN_STREAMING -> ModernStreamingHero(
                        title = "Dune: Part Two",
                        description = "Paul Atreides unites with Chani and the Fremen.",
                        backdropRes = android.R.drawable.ic_menu_gallery
                    )
                    FoxFlixTheme.LIQUID_GLASS -> LiquidGlassHero(
                        title = "Dune: Part Two",
                        description = "Paul Atreides unites with Chani and the Fremen.",
                        backdropRes = android.R.drawable.ic_menu_gallery
                    )
                    FoxFlixTheme.CINEMATIC_HOME -> CinematicHero(
                        title = "Dune: Part Two",
                        description = "Paul Atreides unites with Chani and the Fremen.",
                        backdropRes = android.R.drawable.ic_menu_gallery
                    )
                }

                // Rows based on current theme
                when (currentTheme) {
                    FoxFlixTheme.MODERN_STREAMING -> {
                        FocusableModernHomeRow(title = "Continue Watching", items = exampleItems)
                        FocusableModernHomeRow(title = "Trending Now", items = exampleItems)
                    }
                    FoxFlixTheme.LIQUID_GLASS -> {
                        FocusableLiquidGlassHomeRow(title = "Continue Watching", items = exampleItems)
                        FocusableLiquidGlassHomeRow(title = "Trending Now", items = exampleItems)
                    }
                    FoxFlixTheme.CINEMATIC_HOME -> {
                        FocusableCinematicHomeRow(title = "Continue Watching", items = exampleItems)
                        FocusableCinematicHomeRow(title = "Trending Now", items = exampleItems)
                    }
                }
            }
        }
    }
}
