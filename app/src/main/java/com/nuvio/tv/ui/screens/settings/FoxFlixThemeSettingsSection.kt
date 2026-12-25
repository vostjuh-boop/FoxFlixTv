package com.nuvio.tv.ui.screens.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nuvio.tv.ui.theme.foxflix.FoxFlixTheme
import com.nuvio.tv.ui.theme.foxflix.FoxFlixThemeSwitcher

@Composable
fun FoxFlixThemeSettingsSection(
    modifier: Modifier = Modifier
) {
    var currentTheme by remember { mutableStateOf(FoxFlixTheme.MODERN_STREAMING) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        Text(
            text = "FoxFlix Appearance",
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Choose the visual style of the app",
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(20.dp))

        FoxFlixThemeSwitcher(
            currentTheme = currentTheme,
            onThemeSelected = { selected ->
                currentTheme = selected
                // TODO: save to DataStore and apply globally
            }
        )
    }
}
