package com.example.ioslauncher.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ioslauncher.model.AppItem
import com.example.ioslauncher.ui.components.AppIconView

@Composable
fun AppLibraryPage(
    apps: List<AppItem>,
    onAppClick: (AppItem) -> Unit
) {
    val grouped = remember(apps) {
        apps.groupBy { it.categoryName }.toList().sortedBy { it.first }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = "App Library",
            style = MaterialTheme.typography.headlineSmall,
            color = Color.White,
            modifier = Modifier.padding(bottom = 12.dp, start = 4.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(grouped, key = { it.first }) { (category, categoryApps) ->
                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color.White.copy(alpha = 0.18f))
                        .padding(12.dp)
                ) {
                    Text(
                        text = category,
                        color = Color.White,
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        categoryApps.take(4).chunked(2).forEach { row ->
                            Row(
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                row.forEach { app ->
                                    AppIconView(
                                        app = app,
                                        isJiggleMode = false,
                                        showLabel = false,
                                        iconSize = 48.dp,
                                        onClick = { onAppClick(app) },
                                        onLongClick = {},
                                        onUninstallClick = {}
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
