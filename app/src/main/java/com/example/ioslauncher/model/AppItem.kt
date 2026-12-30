package com.example.ioslauncher.model

import android.content.ComponentName
import android.os.UserHandle
import androidx.compose.ui.graphics.ImageBitmap

data class AppItem(
    val id: String,
    val label: String,
    val packageName: String,
    val componentName: ComponentName,
    val userHandle: UserHandle,
    val icon: ImageBitmap,
    val categoryName: String,
    val badgeCount: Int = 0
)
