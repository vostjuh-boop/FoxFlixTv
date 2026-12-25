package com.nuvio.tv.ui.theme.foxflix

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun FoxFlixHomeLiquidGlass(
    modifier: Modifier = Modifier
) {
    val exampleItems = listOf(
        PosterItem("Inception", android.R.drawable.ic_menu_gallery),
        PosterItem("Interstellar", android.R.drawable.ic_menu_gallery),
        PosterItem("Dune", android.R.drawable.ic_menu_gallery),
        PosterItem("The Matrix", android.R.drawable.ic_menu_gallery)
    )

    FoxFlixThemeProvider(theme = FoxFlixTheme.LIQUID_GLASS) {
        FoxFlixBackground {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                LiquidGlassHero(
                    title = "Dune: Part Two",
                    description = "Paul Atreides unites with Chani and the Fremen while seeking revenge.",
                    backdropRes = android.R.drawable.ic_menu_gallery
                )
                FocusableLiquidGlassHomeRow(title = "Continue Watching", items = exampleItems)
                FocusableLiquidGlassHomeRow(title = "Trending Now", items = exampleItems)
            }
        }
    }
}

@Composable
fun FoxFlixHomeCinematic(
    modifier: Modifier = Modifier
) {
    val exampleItems = listOf(
        PosterItem("Inception", android.R.drawable.ic_menu_gallery),
        PosterItem("Interstellar", android.R.drawable.ic_menu_gallery),
        PosterItem("Dune", android.R.drawable.ic_menu_gallery),
        PosterItem("The Matrix", android.R.drawable.ic_menu_gallery)
    )

    FoxFlixThemeProvider(theme = FoxFlixTheme.CINEMATIC_HOME) {
        FoxFlixBackground {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                CinematicHero(
                    title = "Dune: Part Two",
                    description = "Paul Atreides unites with Chani and the Fremen while seeking revenge.",
                    backdropRes = android.R.drawable.ic_menu_gallery
                )
                FocusableCinematicHomeRow(title = "Continue Watching", items = exampleItems)
                FocusableCinematicHomeRow(title = "Trending Now", items = exampleItems)
            }
        }
    }
}
