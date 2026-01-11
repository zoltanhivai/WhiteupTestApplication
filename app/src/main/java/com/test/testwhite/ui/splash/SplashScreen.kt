package com.test.testwhite.ui.splash

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.navigation.NavController
import com.qqgamer.games.colormemory.navigation.Menu

@Composable
fun StartScreen(
    navController: NavController,
) {

    var loaderState by remember { mutableStateOf(true) }


    WebViewScreen(
        inLoading = { loaderState = it },

        navigate = dropUnlessResumed {
            navController.navigate(Menu)
        }
    )


    if (loaderState) Loader()

}

