package com.test.testwhite.ui.web

import android.net.Uri
import android.webkit.ValueCallback

object WebState {
    var pathCallback: ValueCallback<Array<Uri>>? = null
}