package com.test.testwhite.ui.splash

import android.Manifest
import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Message
import android.provider.MediaStore
import android.util.Log
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.JsResult
import android.webkit.PermissionRequest
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.edit
import androidx.core.net.toUri
import androidx.lifecycle.compose.dropUnlessResumed

const val main_domain = "https://gridviewadr.info"

@Composable
fun WebViewScreen(
    inLoading: (Boolean) -> Unit,
    navigate: () -> Unit,
) {
    Scaffold { padding ->
        WebTermsContent(
            inLoading = inLoading,
            onNavigate = {
                navigate()
            },
            modifier = Modifier.padding(padding)
        )
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebTermsContent(
    modifier: Modifier = Modifier,
    inLoading: (Boolean) -> Unit,
    onNavigate: () -> Unit
) {
    val context = LocalContext.current
    val webView = remember { WebView(context) }
    var popWebView by remember { mutableStateOf<WebView?>(null) }
    val storage = remember { context.getSharedPreferences("storage", Context.MODE_PRIVATE) }
    var pathCallback1 by remember { mutableStateOf<ValueCallback<Array<Uri>>?>(null) }
    var showButton by remember { mutableStateOf(false) }
    var popState by remember { mutableStateOf(false) }

    var permissionRequest by remember { mutableStateOf<PermissionRequest?>(null) }
    val requestPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            permissionRequest?.grant(permissionRequest?.resources)
        } else {
            permissionRequest?.deny()
        }
    }

    // File chooser launcher
    val chooserLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val data = result.data
        pathCallback1?.onReceiveValue(
            WebChromeClient.FileChooserParams.parseResult(
                result.resultCode,
                data
            )
        )
        pathCallback1 = null
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        bitmap?.let {
            val uri = MediaStore.Images.Media.insertImage(
                context.contentResolver,
                it,
                "temp",
                null
            ).toUri()
            pathCallback1?.onReceiveValue(arrayOf(uri))
        }
        pathCallback1 = null
    }

    BackHandler {
        if (webView.canGoBack()) {
            webView.goBack()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            modifier = modifier.fillMaxSize(),
            factory = {
                webView.apply {
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )

                    setSettings()

                    CookieManager.getInstance().apply cookies@{
                        setAcceptCookie(true)
                        setAcceptThirdPartyCookies(this@apply, true)
                    }


                    val openLink = storage.getString("have", null) ?: main_domain
                    loadUrl(openLink)

                    webViewClient = object : WebViewClient() {
                        override fun onPageFinished(view: WebView?, url: String?) {
                            super.onPageFinished(view, url)
                            url?.let {
                                inLoading(false)
                                if (storage.getString("have", null).isNullOrBlank()) {
                                    storage.edit { putString("have", it) }
                                }
                                if (it.startsWith("https://www.freeprivacypolicy.com/")) {
                                    showButton = true
                                }
                            }
                        }

                        override fun shouldOverrideUrlLoading(
                            view: WebView?,
                            request: WebResourceRequest?
                        ): Boolean {
                            Log.d("appTAG", "request: $request")
                            request?.url?.toString()?.let { url ->
                                val intent = when {
                                    url.startsWith("http") -> null
                                    else -> {
                                        Intent(Intent.ACTION_VIEW, url.toUri())
                                    }
                                }
                                intent?.let {
                                    try {
                                        view?.context?.startActivity(it)
                                        return true
                                    } catch (e: Exception) {
                                        Toast.makeText(
                                            context,
                                            "Application not installed",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        e.printStackTrace()
                                        return true
                                    }
                                }
                            }

                            return false
                        }
                    }

                    webChromeClient = object : WebChromeClient() {
                        override fun onShowFileChooser(
                            webView: WebView?,
                            filePathCallback: ValueCallback<Array<Uri>>?,
                            fileChooserParams: FileChooserParams?
                        ): Boolean {
                            pathCallback1 = filePathCallback

                            val options = arrayOf("Camera", "Local Storage")
                            AlertDialog.Builder(context)
                                .setTitle("Choose an option")
                                .setItems(options) { _, which ->
                                    when (which) {
                                        0 -> cameraLauncher.launch(null)
                                        1 -> fileChooserParams?.createIntent()
                                            ?.let { chooserLauncher.launch(it) }
                                    }
                                }
                                .setOnCancelListener {
                                    pathCallback1?.onReceiveValue(null)
                                    pathCallback1 = null
                                }
                                .show()

                            return true
                        }

                        override fun onPermissionRequest(request: PermissionRequest) {
                            permissionRequest = request
                            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
                        }

                        override fun onCreateWindow(
                            view: WebView?,
                            isDialog: Boolean,
                            isUserGesture: Boolean,
                            resultMsg: Message?
                        ): Boolean {
                            val newPopWebView = WebView(context).apply { setSettings() }
                            popWebView = newPopWebView
                            popState = true
                            val transport = resultMsg?.obj as WebView.WebViewTransport
                            transport.webView = popWebView
                            resultMsg.sendToTarget()
                            newPopWebView.webViewClient = object : WebViewClient() {

                                override fun shouldOverrideUrlLoading(
                                    view: WebView?,
                                    request: WebResourceRequest?
                                ): Boolean {
                                    request?.url?.toString()?.let { url ->
                                        // Перевіряємо, чи це команда закриття (наприклад, "javascript:window.close()")
                                        if (url == "javascript:window.close()" || url.contains("close")) {

                                            popState = false // Примусово закриваємо popWebView
                                            newPopWebView.loadUrl("about:blank") // Очищаємо вміст
                                            return true
                                        }
                                        // Обробка інших URL
                                        if (url.startsWith("http")) {
                                            view?.loadUrl(url)
                                            return true
                                        } else {
                                            try {
                                                view?.context?.startActivity(
                                                    Intent(
                                                        Intent.ACTION_VIEW,
                                                        url.toUri()
                                                    )
                                                )
                                                return true
                                            } catch (e: Exception) {

                                                Toast.makeText(
                                                    view?.context,
                                                    "Application not installed",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                                return true
                                            }
                                        }
                                    }
                                    return false
                                }
                            }

                            // Додаємо WebChromeClient для логування JavaScript і закриття
                            newPopWebView.webChromeClient = object : WebChromeClient() {


                                override fun onJsAlert(
                                    view: WebView?,
                                    url: String?,
                                    message: String?,
                                    result: JsResult?
                                ): Boolean {

                                    result?.confirm()
                                    return true
                                }

                                override fun onCloseWindow(window: WebView?) {
                                    super.onCloseWindow(window)
                                    popState = false
                                    popWebView = null
                                }
                            }
                            return true
                        }

                        override fun onCloseWindow(window: WebView?) {
                            super.onCloseWindow(window)
                            popState = false

                        }
                    }
                }
            }
        )

        if (popState) {
            popWebView?.let { view ->
                AndroidView(
                    modifier = Modifier.align(Alignment.Center),
                    factory = {
                        view
                    })
            }
        }


        if (showButton) {
            Button(
                onClick = dropUnlessResumed {
                    onNavigate()
                },
                shape = ShapeDefaults.Medium,
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White,
                    containerColor = Color.Blue
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 40.dp, horizontal = 20.dp)
                    .align(Alignment.BottomCenter)

            ) {
                Text(
                    text = "Apply",
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

fun WebView.setSettings() = this.apply {
    isSaveEnabled = true
    isFocusableInTouchMode = true

    setBackgroundColor(android.graphics.Color.TRANSPARENT)
    settings.apply {
        allowContentAccess = true
        loadWithOverviewMode = true
        useWideViewPort = true
        setSupportMultipleWindows(true)
        mediaPlaybackRequiresUserGesture = true
        cacheMode = WebSettings.LOAD_NORMAL
        loadsImagesAutomatically = true
        loadsImagesAutomatically = true
        mixedContentMode = 0
        domStorageEnabled = true
        saveFormData = true
        allowFileAccess = true
        javaScriptEnabled = true
        javaScriptCanOpenWindowsAutomatically = true
        WebView.setWebContentsDebuggingEnabled(true)
        userAgentString = userAgentString.replace("; wv)", ")")

    }
}





