package com.example.ioslauncher.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ioslauncher.model.AppItem
import com.example.ioslauncher.ui.components.AppIconView
import com.example.ioslauncher.ui.components.DockBar
import com.example.ioslauncher.ui.components.HomeWidgetsRow
import com.example.ioslauncher.ui.components.SpotlightOverlay

private const val APPS_FIRST_PAGE = 16 // 4x4 below Weather/Calendar widgets
private const val APPS_PER_PAGE = 24   // 4x6 on subsequent pages

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun LauncherScreen(
    apps: List<AppItem>,
    onLaunchApp: (AppItem) -> Unit,
    onUninstallApp: (AppItem) -> Unit
) {
    var isJiggleMode by remember { mutableStateOf(false) }
    var isSpotlightOpen by remember { mutableStateOf(false) }

    val dockApps = remember(apps) { apps.take(4) }
    val gridApps = remember(apps) { apps.drop(4) }

    val pages = remember(gridApps) {
        if (gridApps.isEmpty()) emptyList()
        else {
            val first = gridApps.take(APPS_FIRST_PAGE)
            val rest = gridApps.drop(APPS_FIRST_PAGE).chunked(APPS_PER_PAGE)
            listOf(first) + rest
        }
    }

    val totalPageCount = pages.size + 1
    val pagerState = rememberPagerState(pageCount = { totalPageCount })

    BackHandler(enabled = isSpotlightOpen || isJiggleMode) {
        when {
            isSpotlightOpen -> isSpotlightOpen = false
            isJiggleMode -> isJiggleMode = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectTapGestures(
                    onTap = { if (isJiggleMode) isJiggleMode = false },
                    onLongPress = { isJiggleMode = true }
                )
            }
            .pointerInput(Unit) {
                detectVerticalDragGestures { _, dragAmount ->
                    if (dragAmount > 28f && !isSpotlightOpen) {
                        isSpotlightOpen = true
                    }
                }
            }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            if (isJiggleMode) {
                Row(
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.White.copy(alpha = 0.28f))
                            .clickable { isJiggleMode = false }
                            .padding(horizontal = 16.dp, vertical = 6.dp)
                    ) {
                        Text("Done", color = Color.White, fontSize = 14.sp)
                    }
                }
            } else {
                Spacer(modifier = Modifier.height(10.dp))
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) { pageIndex ->
                if (pageIndex < pages.size) {
                    val pageApps = pages[pageIndex]
                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        if (pageIndex == 0) {
                            HomeWidgetsRow()
                            Spacer(modifier = Modifier.height(10.dp))
                        }

                        Column(
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 14.dp, vertical = 4.dp)
                        ) {
                            pageApps.chunked(4).forEach { rowApps ->
                                Row(
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    rowApps.forEach { app ->
                                        AppIconView(
                                            app = app,
                                            isJiggleMode = isJiggleMode,
                                            onClick = {
                                                if (!isJiggleMode) onLaunchApp(app)
                                            },
                                            onLongClick = { isJiggleMode = true },
                                            onUninstallClick = { onUninstallApp(app) },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                    repeat(4 - rowApps.size) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    }
                } else {
                    AppLibraryPage(
                        apps = apps,
                        onAppClick = onLaunchApp
                    )
                }
            }

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.White.copy(alpha = 0.25f))
                        .clickable { isSpotlightOpen = true }
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = "Search",
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Search", color = Color.White, fontSize = 12.sp)
                }
            }

            DockBar(
                dockApps = dockApps,
                isJiggleMode = isJiggleMode,
                onAppClick = { if (!isJiggleMode) onLaunchApp(it) },
                onLongClick = { isJiggleMode = true },
                onUninstallClick = onUninstallApp,
                modifier = Modifier.padding(bottom = 10.dp)
            )
        }

        AnimatedVisibility(
            visible = isSpotlightOpen,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            SpotlightOverlay(
                apps = apps,
                onAppClick = onLaunchApp,
                onDismiss = { isSpotlightOpen = false }
            )
        }
    }
}
