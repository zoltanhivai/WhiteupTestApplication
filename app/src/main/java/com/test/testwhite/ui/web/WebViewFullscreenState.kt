package com.test.testwhite.ui.web

import android.view.View
import android.webkit.WebChromeClient

data class WebViewFullscreenState(
    val isFullscreen: Boolean = false,
    val fullscreenView: View? = null,
    val callback: WebChromeClient.CustomViewCallback? = null
)