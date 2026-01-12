package com.test.testwhite.ui.splash

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavKey
import com.test.testwhite.navigation.Menu
import com.test.testwhite.navigation.Web

@Composable
fun StartScreen(
    viewModel: SplashViewModel = hiltViewModel(),
    navigateTo: (NavKey) -> Unit
) {
    val context = LocalContext.current
    val navState by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.getLink(context)
    }

    LaunchedEffect(navState) {
        when (val state = navState){
            LoadingData -> Unit
            OpenStub -> navigateTo(Menu)
            is OpenWeb -> navigateTo(Web(link = state.link))
        }
    }

    Loader()

}

