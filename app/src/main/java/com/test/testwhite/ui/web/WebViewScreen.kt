package com.test.testwhite.ui.web

import android.Manifest
import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Message
import android.provider.MediaStore
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.PermissionRequest
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.net.toUri

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebViewScreen(
    url: String
) {
    val context = LocalContext.current

    val mainWebView = remember { WebView(context) }
    var popupStack by remember { mutableStateOf(listOf<WebView>()) }
    var permissionRequest by remember { mutableStateOf<PermissionRequest?>(null) }
    var pendingCameraRequest by remember { mutableStateOf(false) }
    var fullscreenState by remember { mutableStateOf(WebViewFullscreenState()) }

    val chooserLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        WebState.pathCallback?.onReceiveValue(
            WebChromeClient.FileChooserParams.parseResult(
                result.resultCode,
                result.data
            )
        )
        WebState.pathCallback = null
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap == null) {
            WebState.pathCallback?.onReceiveValue(null)
            WebState.pathCallback = null
            pendingCameraRequest = false
            return@rememberLauncherForActivityResult
        } else {
            val uri = MediaStore.Images.Media.insertImage(
                context.contentResolver,
                bitmap,
                "temp",
                null
            ).toUri()
            WebState.pathCallback?.onReceiveValue(arrayOf(uri))
        }
        WebState.pathCallback = null
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            if (pendingCameraRequest) {
                pendingCameraRequest = false
                cameraLauncher.launch(null)
            }
            permissionRequest?.grant(permissionRequest?.resources)
        } else {
            pendingCameraRequest = false
            permissionRequest?.deny()
            WebState.pathCallback?.onReceiveValue(null)
            WebState.pathCallback = null
        }
        permissionRequest = null
    }

    BackHandler {
        popupStack.lastOrNull()?.let { topPopup ->
            if (topPopup.canGoBack()) {
                topPopup.goBack()
            } else {
                topPopup.stopLoading()
                topPopup.destroy()
                popupStack = popupStack.dropLast(1)
            }
        }

        if (mainWebView.canGoBack()) {
            mainWebView.goBack()
        }
    }


    fun createClient(context: Context) = object : WebViewClient() {
        override fun onPageFinished(view: WebView?, url: String?) {
            super.onPageFinished(view, url)
            CookieManager.getInstance().flush()
        }

        override fun shouldOverrideUrlLoading(
            view: WebView?,
            request: WebResourceRequest?
        ): Boolean {

            val url = request?.url.toString()
            if (url.startsWith("http")) return false

            return try {
                context.startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
                true
            } catch (e: Exception) {
                Toast.makeText(context, "No app installed", Toast.LENGTH_SHORT).show()
                true
            }
        }
    }


    fun createChromeClient(): WebChromeClient {

        return object : WebChromeClient() {

            override fun onShowCustomView(
                view: View?,
                callback: CustomViewCallback?
            ) {
                Log.d("appTAG", "onShowCustomView: $view")
                fullscreenState = WebViewFullscreenState(
                    isFullscreen = true,
                    fullscreenView = view,
                    callback = callback
                )
            }

            override fun onHideCustomView() {
                fullscreenState.callback?.onCustomViewHidden()
                fullscreenState = WebViewFullscreenState()
            }

            override fun onShowFileChooser(
                webView: WebView?,
                filePathCallback: ValueCallback<Array<Uri>>?,
                fileChooserParams: FileChooserParams?
            ): Boolean {

                WebState.pathCallback?.onReceiveValue(null)
                WebState.pathCallback = filePathCallback

                AlertDialog.Builder(context)
                    .setTitle("Choose option")
                    .setItems(arrayOf("Camera", "Local Storage")) { _, which ->
                        when (which) {
                            0 -> {
                                pendingCameraRequest = true
                                permissionLauncher.launch(Manifest.permission.CAMERA)
                            }

                            1 -> {
                                fileChooserParams?.createIntent()
                                    ?.let { chooserLauncher.launch(it) }
                            }
                        }
                    }
                    .setOnCancelListener {
                        WebState.pathCallback?.onReceiveValue(null)
                        WebState.pathCallback = null
                        pendingCameraRequest = false
                    }
                    .show()

                return true
            }

            override fun onPermissionRequest(request: PermissionRequest?) {
                if (permissionRequest != null) {
                    request?.deny()
                    return
                }
                permissionRequest = request
                permissionLauncher.launch(Manifest.permission.CAMERA)
            }

            // Створення НОВОГО WebView для кожного popup
            override fun onCreateWindow(
                view: WebView?,
                isDialog: Boolean,
                isUserGesture: Boolean,
                resultMsg: Message?
            ): Boolean {

                val popup = WebView(context).apply {

                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )

                    applySettings()

                    CookieManager.getInstance()
                        .setAcceptThirdPartyCookies(this, true)

                    webViewClient = createClient(context)
                    webChromeClient = createChromeClient()
                }

                // Додаємо в стек popup’ів
                popupStack = popupStack + popup

                val transport = resultMsg?.obj as WebView.WebViewTransport
                transport.webView = popup
                resultMsg.sendToTarget()


                return true
            }

            override fun onCloseWindow(window: WebView?) {
                window ?: return
                val toClose = popupStack.firstOrNull { it == window }
                if (toClose != null) {
                    toClose.stopLoading()
                    toClose.destroy()
                    popupStack = popupStack.filterNot { it == toClose }

                }
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            CookieManager.getInstance().flush()
        }
    }

    Box(
        Modifier
            .fillMaxSize()
            .imePadding()

    ) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = {
                mainWebView.apply {

                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )

                    applySettings()

                    CookieManager.getInstance().apply {
                        setAcceptCookie(true)
                        setAcceptThirdPartyCookies(mainWebView, true)
                    }

                    webViewClient = createClient(context)
                    webChromeClient = createChromeClient()

                    loadUrl(url)
                }
            },
            update = {}
        )

        if (popupStack.isNotEmpty()) {
            popupStack.forEach { popupWebView ->
                AndroidView(
                    modifier = Modifier
                        .fillMaxSize()
                        .align(Alignment.Center),
                    factory = { popupWebView },
                    update = {}
                )
            }
        }
    }

    if (fullscreenState.isFullscreen) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = {
                FrameLayout(context).apply {
                    addView(fullscreenState.fullscreenView)
                }
            }
        )
    }
}

fun WebView.applySettings() = this.apply {
    settings.apply {
        javaScriptEnabled = true
        javaScriptCanOpenWindowsAutomatically = true
        domStorageEnabled = true
        allowFileAccess = true
        allowContentAccess = true
        setSupportMultipleWindows(true)
        loadWithOverviewMode = true
        useWideViewPort = true
        cacheMode = WebSettings.LOAD_NORMAL
        mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
        loadsImagesAutomatically = true
        saveFormData = true
        WebView.setWebContentsDebuggingEnabled(true)
        userAgentString = userAgentString.replace("; wv)", ")")
        mediaPlaybackRequiresUserGesture = false

    }
}
