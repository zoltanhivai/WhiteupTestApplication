package com.test.testwhite.ui.settings

import androidx.lifecycle.ViewModel
import com.test.testwhite.data.repo.PrefsManager
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val prefs: PrefsManager,
) : ViewModel() {

    var music: Boolean
        get() = prefs.isMusicEnabled
        set(v) { prefs.isMusicEnabled = v }

    var vibration: Boolean
        get() = prefs.isVibrationEnabled
        set(v) { prefs.isVibrationEnabled = v }
}