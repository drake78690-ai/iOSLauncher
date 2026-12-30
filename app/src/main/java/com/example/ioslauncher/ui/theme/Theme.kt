package com.example.ioslauncher.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val FrostedGlass = Color(0x47FFFFFF)
val FrostedDark = Color(0x661C1C1E)
val iOSRed = Color(0xFFFF3B30)

@Composable
fun IOSLauncherTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color.White,
            background = Color.Transparent,
            surface = FrostedDark
        ),
        content = content
    )
}
