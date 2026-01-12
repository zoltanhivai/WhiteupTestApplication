package com.test.testwhite.ui.results

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun ResultsScreen(
    viewModel: ResultsViewModel = hiltViewModel(),
    onBack:()-> Unit
) {
    ResultsUI(bestScore = viewModel.best, onBack = onBack)
}