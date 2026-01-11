package com.test.testwhite.data.repo

import android.content.Context
import androidx.core.content.edit

class PrefsManager(context: Context) {
    private val prefs = context.getSharedPreferences("tap_master_prefs", Context.MODE_PRIVATE)

    var isMusicEnabled: Boolean
        get() = prefs.getBoolean("music", false)
        set(v) = prefs.edit { putBoolean("music", v) }

    var isVibrationEnabled: Boolean
        get() = prefs.getBoolean("vibration", false)
        set(v) = prefs.edit { putBoolean("vibration", v) }

    var bestScore: Int
        get() = prefs.getInt("best_score", 0)
        set(v) = prefs.edit { putInt("best_score", v) }

}