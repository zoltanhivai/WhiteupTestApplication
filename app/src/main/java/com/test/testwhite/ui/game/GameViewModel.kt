package com.test.testwhite.ui.game

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.testwhite.data.repo.PrefsManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.random.Random

@HiltViewModel
class GameViewModel @Inject constructor(
    private val prefs: PrefsManager
) : ViewModel() {

    val colorSequence = mutableStateListOf<Int>() // 0..3
    val playerInput = mutableStateListOf<Int>()
    val currentStep = mutableStateOf(-1)
    val isShowing = mutableStateOf(false)
    val gameOver = mutableStateOf(false)
    val level = mutableStateOf(1)
    val score = mutableStateOf(0)

    fun startGame() {
        reset()
        addColor()
        showSequence()
    }

    private fun addColor() {
        colorSequence.add(Random.nextInt(0, 4))
    }

    private fun reset() {
        colorSequence.clear()
        playerInput.clear()
        currentStep.value = -1
        isShowing.value = false
        gameOver.value = false
        level.value = 1
        score.value = 0
    }


    fun showSequence() {
        isShowing.value = true
        playerInput.clear()
        viewModelScope.launch {
            delay(500)
            for (i in colorSequence.indices) {
                currentStep.value = colorSequence[i]
                delay(600)
                currentStep.value = -1
                delay(250)
            }
            isShowing.value = false
        }
    }

    fun onColorPressed(index: Int)  {
        if(colorSequence.isNotEmpty()) {
            if (isShowing.value || gameOver.value) return

            // Заборона виходу за межі послідовності
            if (playerInput.size >= colorSequence.size) return

            playerInput.add(index)
            val step = playerInput.lastIndex

            // --- важлива перевірка меж ---
            if (step >= colorSequence.size) {
                gameOver.value = true
                saveBestScore()
                return
            }

            if (playerInput[step] != colorSequence[step]) {
                gameOver.value = true
                saveBestScore()
                return
            }

            // Користувач завершив послідовність
            if (playerInput.size == colorSequence.size) {
                score.value++
                level.value++

                viewModelScope.launch {
                    delay(500)
                    addColor()
                    showSequence()
                }
            }

        }
    }

    fun vibrationEnabled(): Boolean = prefs.isVibrationEnabled

    private fun saveBestScore() {
        if (score.value > prefs.bestScore)
            prefs.bestScore = score.value
    }
}