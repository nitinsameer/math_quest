package com.nishaantech.mathwiz.data

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.sin

/**
 * SoundManager provides audio feedback for quiz interactions.
 * 
 * ✅ FIX #12: Proper coroutine lifecycle management
 * - Coroutines are properly cancelled on cleanup
 * - No memory leaks from uncancelled coroutines
 * - Tied to app lifecycle via MathWizApp
 */
object SoundManager {

    private var scope: CoroutineScope? = null
    private const val SAMPLE_RATE = 44100

    var enabled = true

    /**
     * Initialize SoundManager with a new coroutine scope.
     * Called from MathWizApp.onCreate()
     */
    fun initialize() {
        if (scope != null) {
            // Already initialized, clean up old scope first
            cleanup()
        }
        scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    }

    /**
     * Cleanup SoundManager and cancel all pending coroutines.
     * Called from MathWizApp.onTerminate() or when reinitializing
     * 
     * ✅ FIX #12: Properly cancel all coroutines to prevent leaks
     */
    fun cleanup() {
        scope?.coroutineContext?.get(kotlinx.coroutines.Job)?.cancel()
        scope = null
    }

    // C5 → E5 → G5 ascending chime
    fun playCorrect()  = play(listOf(523.25 to 90,  659.25 to 90,  783.99 to 160))

    // Eb4 → B3 descending thud
    fun playWrong()    = play(listOf(311.13 to 130, 246.94 to 220))

    // C5 → E5 → G5 → C6 fanfare
    fun playComplete() = play(listOf(523.25 to 110, 659.25 to 110, 783.99 to 110, 1046.50 to 380))

    // Badge unlock: G5 → B5 → D6 → G6 → B6 celebratory chime with extra flair
    fun playBadgeUnlock() = play(listOf(
        783.99 to 100,   // G5
        987.77 to 100,   // B5
        1174.66 to 100,  // D6
        1567.98 to 200,  // G6 (longer)
        1975.53 to 300   // B6 (triumphant finish)
    ))

    private fun play(notes: List<Pair<Double, Int>>) {
        if (!enabled) return
        
        // ✅ FIX #12: Check if scope is initialized before launching
        val currentScope = scope
        if (currentScope == null) {
            com.nishaantech.mathwiz.util.Logger.warning("SoundManager", "SoundManager not initialized. Call initialize() first.")
            return
        }
        
        currentScope.launch {
            notes.forEach { (freq, ms) ->
                val samples = generateNote(freq, ms)
                val track   = buildTrack(samples)
                track.play()
                delay(ms.toLong() + 20L)
                track.stop()
                track.release()
            }
        }
    }

    private fun generateNote(freqHz: Double, durationMs: Int): ShortArray {
        val n       = SAMPLE_RATE * durationMs / 1000
        val attack  = SAMPLE_RATE * 8  / 1000
        val release = SAMPLE_RATE * 25 / 1000
        return ShortArray(n) { i ->
            val env = when {
                i < attack      -> i.toDouble() / attack
                i > n - release -> (n - i).toDouble() / release
                else            -> 1.0
            }.coerceIn(0.0, 1.0)
            (sin(2.0 * PI * freqHz * i / SAMPLE_RATE) * env * 0.65 * Short.MAX_VALUE)
                .toInt().toShort()
        }
    }

    private fun buildTrack(samples: ShortArray): AudioTrack =
        AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setSampleRate(SAMPLE_RATE)
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setBufferSizeInBytes(samples.size * 2)
            .setTransferMode(AudioTrack.MODE_STATIC)
            .build()
            .also { it.write(samples, 0, samples.size) }
}
