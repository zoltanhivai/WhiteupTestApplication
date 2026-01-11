package com.test.testwhite.ui.results

import androidx.lifecycle.ViewModel
import com.test.testwhite.data.repo.PrefsManager
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ResultsViewModel @Inject constructor(
    private val prefs: PrefsManager
) : ViewModel() {
    val best: Int get() = prefs.bestScore
}