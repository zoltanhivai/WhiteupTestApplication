package com.test.testwhite.ui.splash

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.testwhite.DOMAIN
import com.test.testwhite.OPEN_WEB
import com.test.testwhite.data.repo.DataLoader
import com.test.testwhite.data.repo.HolderData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject



@HiltViewModel
class SplashViewModel @Inject constructor(
    private val dataHolder: HolderData
) : ViewModel() {

    private val _state = MutableStateFlow<LoadState>(LoadingData)
    val state = _state.asStateFlow()

    fun getLink(context: Context) {
        viewModelScope.launch {
            if (OPEN_WEB) {

                val openLink = dataHolder.getFromStorage() ?: run {
                    val dataLoader = DataLoader(context)
                    val data = dataLoader.getAppData()

                    val attrArgs = data.attr?.let {
                        "&" + mapToQueryString(it)
                    } ?: ""

                    "$DOMAIN?gaid=${data.gaid}&apps_id=${data.uuid}$attrArgs".also {
                        dataHolder.saveToStorage(it)
                    }
                }

                _state.emit(OpenWeb(link = DOMAIN))
            } else _state.emit(OpenStub)
        }
    }


    private fun mapToQueryString(map: MutableMap<String, Any>): String {
        return map.entries.joinToString("&") { (key, value) -> "$key=$value" }
    }
}