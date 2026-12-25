package com.nuvio.tv.ui.theme.foxflix

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FoxFlixHomeExample(
    modifier: Modifier = Modifier
) {
    val exampleItems = listOf(
        PosterItem("Inception", android.R.drawable.ic_menu_gallery),
        PosterItem("Interstellar", android.R.drawable.ic_menu_gallery),
        PosterItem("Dune", android.R.drawable.ic_menu_gallery),
        PosterItem("The Matrix", android.R.drawable.ic_menu_gallery),
        PosterItem("Blade Runner", android.R.drawable.ic_menu_gallery)
    )

    FoxFlixThemeProvider(theme = FoxFlixTheme.MODERN_STREAMING) {
        FoxFlixBackground {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                ModernStreamingHero(
                    title = "Dune: Part Two",
                    description = "Paul Atreides unites with Chani and the Fremen while seeking revenge against the conspirators who destroyed his family.",
                    backdropRes = android.R.drawable.ic_menu_gallery
                )

                FocusableModernHomeRow(
                    title = "Continue Watching",
                    items = exampleItems
                )

                FocusableModernHomeRow(
                    title = "Trending Now",
                    items = exampleItems.shuffled()
                )

                FocusableModernHomeRow(
                    title = "Because You Watched",
                    items = exampleItems
                )
            }
        }
    }
}
