package com.test.testwhite.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable



@Serializable
data object Start :NavKey
@Serializable
data object Menu : NavKey
@Serializable
data object Settings : NavKey
@Serializable
data object Game : NavKey
@Serializable
data object Results : NavKey
@Serializable
data object Rules : NavKey

@Serializable
data class Web(val link: String ) :NavKey

