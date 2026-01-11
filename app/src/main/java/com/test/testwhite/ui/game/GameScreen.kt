package com.test.testwhite.ui.game

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun GameScreen(
    navController: NavController,
    viewModel: GameViewModel = hiltViewModel()
) {
    val activeColors = remember { mutableStateListOf(false, false, false, false) }

    LaunchedEffect(viewModel.currentStep.value) {
        if (viewModel.currentStep.value in 0..3) {
            activeColors[viewModel.currentStep.value] = true
            delay(300)
            activeColors[viewModel.currentStep.value] = false
        }
    }

    GameUI(
        colorsActive = activeColors,
        isShowing = viewModel.isShowing.value,
        isGameOver = viewModel.gameOver.value,
        level = viewModel.level.value,
        onStart = { viewModel.startGame() },
        onPress = { viewModel.onColorPressed(it) },
        vibration = viewModel.vibrationEnabled()
    )
}