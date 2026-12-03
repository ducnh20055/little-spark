package com.example.littlespark.ui.components

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import com.example.littlespark.R
import java.util.concurrent.atomic.AtomicBoolean

class SoundFeedbackController(
    context: Context,
    private val soundEnabled: () -> Boolean
) {
    private val appContext = context.applicationContext
    private val soundPool: SoundPool?
    private val loadedIds = mutableSetOf<Int>()
    private val isReleased = AtomicBoolean(false)

    private val successSoundId: Int
    private val failSoundId: Int

    init {
        var pool: SoundPool? = null
        var successId = 0
        var failId = 0

        try {
            val attributes = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()

            pool = SoundPool.Builder()
                .setMaxStreams(4)
                .setAudioAttributes(attributes)
                .build()

            pool.setOnLoadCompleteListener { _, sampleId, status ->
                if (status == 0 && !isReleased.get()) {
                    synchronized(loadedIds) {
                        loadedIds.add(sampleId)
                    }
                }
            }

            successId = pool.load(appContext, R.raw.success, 1)
            failId = pool.load(appContext, R.raw.fail, 1)
        } catch (_: Throwable) {
            pool = null
        }

        soundPool = pool
        successSoundId = successId
        failSoundId = failId
    }

    fun playCorrectSound() {
        playSample(soundId = successSoundId, volume = 0.9f, rate = 1.0f)
    }

    fun playIncorrectSound() {
        playSample(soundId = failSoundId, volume = 0.8f, rate = 1.0f)
    }

    fun playCompleteLessonSound() {
        playSample(soundId = successSoundId, volume = 1.0f, rate = 1.05f)
    }

    fun playUnlockBadgeSound() {
        playSample(soundId = successSoundId, volume = 1.0f, rate = 1.12f)
    }

    private fun playSample(soundId: Int, volume: Float, rate: Float) {
        val pool = soundPool ?: return
        if (!soundEnabled() || isReleased.get() || soundId == 0) return
        val isReady = synchronized(loadedIds) { loadedIds.contains(soundId) }
        if (!isReady) return

        pool.play(
            /* soundID = */ soundId,
            /* leftVolume = */ volume,
            /* rightVolume = */ volume,
            /* priority = */ 1,
            /* loop = */ 0,
            /* rate = */ rate
        )
    }

    fun release() {
        if (isReleased.compareAndSet(false, true)) {
            synchronized(loadedIds) {
                loadedIds.clear()
            }
            soundPool?.release()
        }
    }
}