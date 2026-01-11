package com.test.testwhite.data.repo

import android.content.Context
import javax.inject.Inject
import javax.inject.Singleton
import androidx.core.content.edit

@Singleton
class HolderData @Inject constructor(context: Context) {

    private val storage = context.getSharedPreferences("Gfvgffgvgcd", Context.MODE_PRIVATE)

    fun saveToStorage(item: String) {
        storage.edit { putString("nvjgfhh", item) }
    }

    fun getFromStorage(): String? {
        return storage.getString("nvjgfhh", null)
    }

}