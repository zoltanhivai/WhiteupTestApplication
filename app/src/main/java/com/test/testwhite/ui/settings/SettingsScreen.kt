package com.test.testwhite.ui.settings

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.test.testwhite.App
import com.test.testwhite.di.MusicEntryPoint
import dagger.hilt.android.EntryPointAccessors

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel(),
    onBack:()-> Unit
) {
    val appContext = LocalContext.current.applicationContext as App
    val musicManager = EntryPointAccessors.fromApplication(
        appContext,
        MusicEntryPoint::class.java
    ).musicManager()

    SettingsUI(
        initialMusic = viewModel.music,
        onMusicChange = {
            viewModel.music = it
            if (it) musicManager.play() else musicManager.pause()
        },
        onBack = onBack
    )
}