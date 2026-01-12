package com.test.testwhite.navigation

import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene
import androidx.navigation3.scene.SceneStrategy
import androidx.navigation3.scene.SceneStrategyScope
import com.test.testwhite.navigation.scene.UnlockOrientationScene

const val META_UNLOCK = "unlock"

class AppSceneStrategy<T : Any>() : SceneStrategy<T> {
    override fun SceneStrategyScope<T>.calculateScene(entries: List<NavEntry<T>>): Scene<T>? {
        val lastEntry = entries.lastOrNull() ?: return null
        return if (lastEntry.metadata[META_UNLOCK] == true) {
            UnlockOrientationScene(
                key = lastEntry.contentKey,
                entry = lastEntry,
                previousEntries = entries.dropLast(1),
            )
        } else null
    }

}