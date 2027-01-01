package com.nuvio.tv.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.nuvio.tv.ui.theme.NuvioTheme
import com.nuvio.tv.ui.v2.appearance.LocalV2Appearance

/**
 * Shared horizontal content gutter for detail and collection pages.
 * V2 pages use the tighter cinematic inset; Original keeps its established theme spacing.
 */
internal fun foxFlixScreenHorizontalInsetDp(isV2: Boolean, originalInsetDp: Float): Dp =
    if (isV2) 24.dp else originalInsetDp.dp

@Composable
internal fun foxFlixScreenHorizontalInset(): Dp =
    foxFlixScreenHorizontalInsetDp(
        isV2 = LocalV2Appearance.current != null,
        originalInsetDp = NuvioTheme.spacing.xxxl.value
    )
