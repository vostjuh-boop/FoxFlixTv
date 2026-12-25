package com.nuvio.tv.ui.theme.foxflix

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FoxFlixThemeSwitcher(
    currentTheme: FoxFlixTheme,
    onThemeSelected: (FoxFlixTheme) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = "FoxFlix Theme",
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Medium
        )
        Spacer(modifier = Modifier.height(16.dp))

        FoxFlixTheme.entries.forEach { theme ->
            ThemeOption(
                theme = theme,
                isSelected = theme == currentTheme,
                onClick = { onThemeSelected(theme) }
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ThemeOption(
    theme: FoxFlixTheme,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val colors = FoxFlixThemes.get(theme)
    val borderColor = if (isSelected) colors.gold else colors.glassBorder.copy(alpha = 0.4f)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(colors.surface)
            .border(2.dp, borderColor, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = theme.displayName,
                color = colors.textPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = theme.description,
                color = colors.textSecondary,
                fontSize = 13.sp
            )
        }

        // Color preview dots
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            ColorDot(colors.primary)
            ColorDot(colors.accent)
            ColorDot(colors.gold)
        }
    }
}

@Composable
private fun ColorDot(color: Color) {
    Spacer(
        modifier = Modifier
            .size(18.dp)
            .clip(RoundedCornerShape(50))
            .background(color)
    )
}

private val FoxFlixTheme.displayName: String
    get() = when (this) {
        FoxFlixTheme.LIQUID_GLASS -> "Liquid Glass"
        FoxFlixTheme.CINEMATIC_HOME -> "Cinematic Home"
        FoxFlixTheme.MODERN_STREAMING -> "Modern Streaming"
    }

private val FoxFlixTheme.description: String
    get() = when (this) {
        FoxFlixTheme.LIQUID_GLASS -> "Frosted glass & depth"
        FoxFlixTheme.CINEMATIC_HOME -> "Filmisch & immersief"
        FoxFlixTheme.MODERN_STREAMING -> "Strak & high-end"
    }
