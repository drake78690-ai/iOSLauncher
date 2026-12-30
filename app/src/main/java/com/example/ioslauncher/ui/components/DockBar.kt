package com.example.ioslauncher.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ioslauncher.model.AppItem

@Composable
fun DockBar(
    dockApps: List<AppItem>,
    isJiggleMode: Boolean,
    onAppClick: (AppItem) -> Unit,
    onLongClick: () -> Unit,
    onUninstallClick: (AppItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val dockShape = RoundedCornerShape(32.dp)
    Row(
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp)
            .clip(dockShape)
            .background(Color.White.copy(alpha = 0.24f))
            .border(0.6.dp, Color.White.copy(alpha = 0.30f), dockShape)
            .padding(vertical = 10.dp, horizontal = 8.dp)
    ) {
        dockApps.take(4).forEach { app ->
            AppIconView(
                app = app,
                isJiggleMode = isJiggleMode,
                showLabel = false,
                iconSize = 58.dp,
                onClick = { onAppClick(app) },
                onLongClick = onLongClick,
                onUninstallClick = { onUninstallClick(app) }
            )
        }
    }
}
