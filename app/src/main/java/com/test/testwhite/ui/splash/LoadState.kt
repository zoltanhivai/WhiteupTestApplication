package com.test.testwhite.ui.splash


sealed interface LoadState

data object LoadingData : LoadState
data object OpenStub : LoadState
data class OpenWeb(val link: String): LoadState
