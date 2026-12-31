package com.nuvio.tv.ui.screens.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.nuvio.tv.R
import com.nuvio.tv.data.local.V2AppearancePreferenceStore
import com.nuvio.tv.domain.model.FoxFlixHomeStyle
import com.nuvio.tv.domain.model.V2AppearancePreferences
import kotlinx.coroutines.launch

/** TV-remote friendly selector backed by the same local preference used by the live home screen. */
@Composable
internal fun FoxFlixHomeStyleControl() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val preferences by remember(context) {
        V2AppearancePreferenceStore.flow(context)
    }.collectAsState(initial = V2AppearancePreferences())

    V2VisualOptions(
        title = stringResource(R.string.foxflix_home_style_title),
        selectedValue = preferences.foxFlixHomeStyle,
        options = listOf(
            FoxFlixHomeStyle.ORIGINAL to stringResource(R.string.foxflix_home_style_original),
            FoxFlixHomeStyle.NETFLIX to stringResource(R.string.foxflix_home_style_netflix),
            FoxFlixHomeStyle.CINEMATIC_GLASS to stringResource(R.string.foxflix_home_style_cinematic)
        ),
        onSelect = { selected ->
            if (selected != preferences.foxFlixHomeStyle) {
                scope.launch {
                    V2AppearancePreferenceStore.update(context) {
                        it.copy(foxFlixHomeStyle = selected)
                    }
                }
            }
        }
    )
}
