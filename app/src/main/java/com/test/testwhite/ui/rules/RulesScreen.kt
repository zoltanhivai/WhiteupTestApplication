package com.test.testwhite.ui.rules

import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun RulesScreen(navController: NavController) {
    RulesUI(onBack = { navController.popBackStack() })
}