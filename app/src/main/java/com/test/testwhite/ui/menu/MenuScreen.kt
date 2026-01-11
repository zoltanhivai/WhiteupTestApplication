package com.test.testwhite.ui.menu

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.qqgamer.games.colormemory.navigation.Game
import com.qqgamer.games.colormemory.navigation.Results
import com.qqgamer.games.colormemory.navigation.Rules
import com.qqgamer.games.colormemory.navigation.Settings

@Composable
fun MenuScreen(navController: NavController) {
    Log.d("appTAG", "MenuScreen: ")
    MenuUI(
        onPlay = { navController.navigate(Game) },
        onSettings = { navController.navigate(Settings) },
        onResults = { navController.navigate(Results) },
        onRules = { navController.navigate(Rules) }
    )
}