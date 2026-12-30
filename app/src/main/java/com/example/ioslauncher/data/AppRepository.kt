package com.example.ioslauncher.data

import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.LauncherActivityInfo
import android.content.pm.LauncherApps
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Process
import android.os.UserHandle
import androidx.compose.ui.graphics.asImageBitmap
import com.example.ioslauncher.model.AppItem
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class AppRepository(private val context: Context) {

    private val launcherApps =
        context.getSystemService(Context.LAUNCHER_APPS_SERVICE) as LauncherApps

    fun observeInstalledApps(): Flow<List<AppItem>> = callbackFlow {
        trySend(loadApps())

        val callback = object : LauncherApps.Callback() {
            override fun onPackageRemoved(packageName: String?, user: UserHandle?) {
                trySend(loadApps())
            }

            override fun onPackageAdded(packageName: String?, user: UserHandle?) {
                trySend(loadApps())
            }

            override fun onPackageChanged(packageName: String?, user: UserHandle?) {
                trySend(loadApps())
            }

            override fun onPackagesAvailable(
                packageNames: Array<out String>?, user: UserHandle?, replacing: Boolean
            ) {
                trySend(loadApps())
            }

            override fun onPackagesUnavailable(
                packageNames: Array<out String>?, user: UserHandle?, replacing: Boolean
            ) {
                trySend(loadApps())
            }
        }

        launcherApps.registerCallback(callback)
        awaitClose { launcherApps.unregisterCallback(callback) }
    }

    private fun loadApps(): List<AppItem> {
        val currentUser = Process.myUserHandle()
        val activities: List<LauncherActivityInfo> =
            launcherApps.getActivityList(null, currentUser)

        return activities
            .filter { it.applicationInfo.packageName != context.packageName }
            .map { info ->
                val category = mapCategory(info.applicationInfo.category)
                val iconBitmap = info.getIcon(0).toBitmap(144).asImageBitmap()
                AppItem(
                    id = info.componentName.flattenToShortString(),
                    label = info.label.toString(),
                    packageName = info.applicationInfo.packageName,
                    componentName = info.componentName,
                    userHandle = info.user,
                    icon = iconBitmap,
                    categoryName = category
                )
            }
            .sortedBy { it.label.lowercase() }
    }

    fun launchApp(app: AppItem) {
        launcherApps.startMainActivity(app.componentName, app.userHandle, null, null)
    }

    fun uninstallApp(packageName: String) {
        val intent = Intent(Intent.ACTION_DELETE).apply {
            data = Uri.parse("package:$packageName")
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        context.startActivity(intent)
    }

    private fun mapCategory(category: Int): String = when (category) {
        ApplicationInfo.CATEGORY_SOCIAL -> "Social"
        ApplicationInfo.CATEGORY_GAME -> "Games"
        ApplicationInfo.CATEGORY_AUDIO,
        ApplicationInfo.CATEGORY_VIDEO,
        ApplicationInfo.CATEGORY_IMAGE -> "Entertainment"
        ApplicationInfo.CATEGORY_PRODUCTIVITY -> "Productivity"
        ApplicationInfo.CATEGORY_MAPS -> "Travel"
        ApplicationInfo.CATEGORY_NEWS -> "Reading"
        else -> "Utilities"
    }

    private fun Drawable.toBitmap(sizePx: Int): Bitmap {
        val bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        setBounds(0, 0, canvas.width, canvas.height)
        draw(canvas)
        return bitmap
    }
}
