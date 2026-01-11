package com.test.testwhite.ui.results

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@Composable
fun ResultsScreen(
    navController: NavController,
    viewModel: ResultsViewModel = hiltViewModel()
) {
    ResultsUI(bestScore = viewModel.best, onBack = { navController.popBackStack() })
}