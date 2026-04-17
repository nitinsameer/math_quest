package com.nishaantech.englishquest.data

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlin.concurrent.thread
import kotlin.math.PI
import kotlin.math.sin

/**
 * Plays short synthesised sound effects without requiring any audio asset files.
 * All sounds are generated as PCM sine waves at runtime.
 *
 * Effects:
 *  - [playCorrect] — rising three-note arpeggio (G5 → B5 → D6)
 *  - [playWrong]   — descending two-note drop (G3 → E3)
 *  - [playCoin]    — quick two-note fanfare (G5 → C6) with sustain
 */
object SoundManager {

    private const val SAMPLE_RATE = 44100

    fun playCorrect() = if (SoundSettings.isSfxEnabled) playSequence(listOf(784f to 110, 988f to 110, 1175f to 220)) else Unit
    fun playWrong()   = if (SoundSettings.isSfxEnabled) playSequence(listOf(196f to 180,  165f to 300)) else Unit
    fun playCoin()    = if (SoundSettings.isSfxEnabled) playSequence(listOf(784f to 80, 1047f to 80, 1319f to 200)) else Unit
    fun playRewardUnlock() = if (SoundSettings.isSfxEnabled) playSequence(listOf(523f to 100, 659f to 100, 784f to 100, 988f to 200)) else Unit

    // ── Internal ──────────────────────────────────────────────────────────────

    private fun playSequence(notes: List<Pair<Float, Int>>) {
        thread(isDaemon = true) {
            for ((freq, ms) in notes) {
                val buf   = sine(freq, ms)
                val track = buildTrack(buf.size * 2)
                track.write(buf, 0, buf.size)
                track.play()
                Thread.sleep(ms.toLong() + 25L)
                track.stop()
                track.release()
            }
        }
    }

    /**
     * Generates a sine wave with a short attack and release envelope.
     * @param amplitude 0.0–1.0; kept at 0.65 to avoid clipping.
     */
    private fun sine(freq: Float, durationMs: Int, amplitude: Double = 0.65): ShortArray {
        val n       = SAMPLE_RATE * durationMs / 1000
        val attack  = (n * 0.06).toInt().coerceAtLeast(1)
        val release = (n * 0.28).toInt().coerceAtLeast(1)
        return ShortArray(n) { i ->
            val angle = 2.0 * PI * freq * i / SAMPLE_RATE
            val env   = when {
                i < attack      -> i.toDouble() / attack
                i > n - release -> (n - i).toDouble() / release
                else            -> 1.0
            }.coerceIn(0.0, 1.0)
            (sin(angle) * env * amplitude * Short.MAX_VALUE).toInt().toShort()
        }
    }

    private fun buildTrack(bufferBytes: Int): AudioTrack =
        AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(SAMPLE_RATE)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setBufferSizeInBytes(bufferBytes)
            .setTransferMode(AudioTrack.MODE_STATIC)
            .build()
}
