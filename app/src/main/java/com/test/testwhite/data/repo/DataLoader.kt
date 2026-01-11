package com.test.testwhite.data.repo

import android.content.Context
import com.appsflyer.AppsFlyerConversionListener
import com.appsflyer.AppsFlyerLib
import com.google.android.gms.ads.identifier.AdvertisingIdClient
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Singleton

@Singleton
class DataLoader(
    private val context: Context
) {
    private val clientData = CompletableDeferred<MutableMap<String, Any>?>()

    private val conversionListener = object : AppsFlyerConversionListener {

        override fun onConversionDataSuccess(data: MutableMap<String, Any>?) {
//            Log.d("appTAG", "onConversionDataSuccess: $data ")
            clientData.complete(data)
        }

        override fun onConversionDataFail(error: String?) {
//            Log.e("appTAG", "onConversionDataFail: $error")
            clientData.complete(null)
        }

        override fun onAppOpenAttribution(data: MutableMap<String, String>?) {
            clientData.complete(null)
        }

        override fun onAttributionFailure(error: String?) {
//            Log.e("appTAG", "onAttributionFailure: $error")
            clientData.complete(null)
        }
    }

    init  {
        AppsFlyerLib
            .getInstance()
            .init("meiRfX5YUWA8GTeZqkkkFD", conversionListener, context)
            .start(context)

    }

    suspend fun getAppData(): FinData {
        return FinData(
            uuid = getUuid(),
            gaid = getGaid(),
            attr = clientData.await(),
        )
    }

    private fun getUuid(): String {
        return try {
            AppsFlyerLib.getInstance().getAppsFlyerUID(context) ?: ""

        } catch (e: Exception) {
            ""
        }
    }

    suspend fun getGaid() = withContext(Dispatchers.IO) {
        try {
            AdvertisingIdClient.getAdvertisingIdInfo(context).id ?: ""
        } catch (e: Exception) {
            ""
        }
    }
}

data class  FinData(
    val uuid:String,
    val attr: MutableMap<String, Any>?,
    val gaid: String
)