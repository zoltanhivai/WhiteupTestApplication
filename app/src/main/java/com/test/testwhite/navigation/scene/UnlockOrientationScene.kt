package com.test.testwhite.navigation.scene

import android.content.pm.ActivityInfo
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene
import com.test.testwhite.ui.tools.ScreenOrientation


class UnlockOrientationScene<T : Any>(
    override val key: Any,
    override val previousEntries: List<NavEntry<T>>,
    private val entry: NavEntry<T>,
) : Scene<T> {

    override val entries: List<NavEntry<T>> = listOf(entry)
    override val content: @Composable () -> Unit = {
        ScreenOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED)
        entry.Content()

    }
}