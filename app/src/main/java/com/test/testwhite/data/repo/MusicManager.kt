package com.test.testwhite.data.repo

import android.content.Context
import android.media.MediaPlayer
import com.test.testwhite.R
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.apply

@Singleton
class MusicManager @Inject constructor(
     private val context: Context
) {
    private var player: MediaPlayer? = null
    private var isPrepared = false

    private fun ensurePlayer() {
        if (player == null) {
            player = MediaPlayer.create(context, R.raw.background_music).apply {
                isLooping = true
                setOnPreparedListener { isPrepared = true }
                setOnErrorListener { _, _, _ ->
                    release()
                    player = null
                    isPrepared = false
                    true
                }
            }
            isPrepared = true
        }
    }

    fun play() {
        ensurePlayer()
        if (isPrepared && player?.isPlaying == false) player?.start()
    }

    fun pause() {
        if (player?.isPlaying == true) player?.pause()
    }

    fun stopAndRelease() {
        player?.stop()
        player?.release()
        player = null
        isPrepared = false
    }
}