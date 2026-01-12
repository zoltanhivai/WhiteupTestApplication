package com.test.testwhite.navigation.entryprovider

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import com.test.testwhite.navigation.Game
import com.test.testwhite.navigation.META_UNLOCK
import com.test.testwhite.navigation.Menu
import com.test.testwhite.navigation.Results
import com.test.testwhite.navigation.Rules
import com.test.testwhite.navigation.Settings
import com.test.testwhite.navigation.Start
import com.test.testwhite.navigation.Web
import com.test.testwhite.ui.game.GameScreen
import com.test.testwhite.ui.menu.MenuScreen
import com.test.testwhite.ui.results.ResultsScreen
import com.test.testwhite.ui.rules.RulesScreen
import com.test.testwhite.ui.settings.SettingsScreen
import com.test.testwhite.ui.splash.StartScreen
import com.test.testwhite.ui.web.WebViewScreen


@Composable
fun appEntryProvider(
    backStack: NavBackStack<NavKey>
) = entryProvider {

    entry<Start> { key ->
        StartScreen {
            backStack.add(it)
            backStack.remove(key)
        }
    }

    entry<Menu> {
        MenuScreen(
            onPlay = { backStack.add(Game) },
            onRules = { backStack.add(Rules) },
            onResults = { backStack.add(Results) },
            onSettings = { backStack.add(Settings) })
    }

    entry<Game> {
        GameScreen()
    }

    entry<Settings> {
        SettingsScreen {
            backStack.removeLastOrNull()
        }
    }

    entry<Results> {
        ResultsScreen {
            backStack.removeLastOrNull()
        }
    }

    entry<Rules> {
        RulesScreen {
            backStack.removeLastOrNull()
        }
    }


    entry<Web>(
        metadata = mapOf(META_UNLOCK to true)

    ) { key ->
        WebViewScreen(key.link)

    }

}

