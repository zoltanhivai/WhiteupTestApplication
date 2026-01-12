package com.test.testwhite

import android.app.Application
import com.onesignal.OneSignal
import dagger.hilt.android.HiltAndroidApp

const val DOMAIN = "https://lk.nsq.market/en/tools/testing"

const val OPEN_WEB = false

@HiltAndroidApp
class App: Application() {
    override fun onCreate() {
        super.onCreate()
        OneSignal.initWithContext(this, "99dbc511-0e50-4526-9d30-c0a887d7961c")
    }
}

