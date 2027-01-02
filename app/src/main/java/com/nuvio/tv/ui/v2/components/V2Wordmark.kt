package com.nuvio.tv.ui.v2.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text
import com.nuvio.tv.R

/** FoxFlix identity shared by the TV's top navigation and expanded main menu. */
@Composable
fun V2Wordmark(modifier: Modifier = Modifier, size: TextUnit = 32.sp) {
    val appName = stringResource(R.string.app_name)
    Row(
        modifier = modifier.semantics { contentDescription = appName },
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(R.drawable.foxflix_launcher_foreground),
            contentDescription = null,
            modifier = Modifier.size(size.value.dp * 0.9f)
        )
        Text(
            text = appName,
            style = MaterialTheme.typography.titleLarge.copy(
                fontSize = size,
                fontWeight = FontWeight.Bold
            ),
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1
        )
    }
}
