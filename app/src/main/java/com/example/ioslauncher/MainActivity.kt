package com.example.ioslauncher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import com.example.ioslauncher.data.AppRepository
import com.example.ioslauncher.ui.screens.LauncherScreen
import com.example.ioslauncher.ui.theme.IOSLauncherTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val repository = remember { AppRepository(applicationContext) }
            val apps by repository.observeInstalledApps().collectAsState(initial = emptyList())

            IOSLauncherTheme {
                LauncherScreen(
                    apps = apps,
                    onLaunchApp = { repository.launchApp(it) },
                    onUninstallApp = { repository.uninstallApp(it.packageName) }
                )
            }
        }
    }
}
