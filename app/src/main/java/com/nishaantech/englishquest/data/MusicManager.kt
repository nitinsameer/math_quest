package com.nishaantech.englishquest.data

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlin.concurrent.thread
import kotlin.math.PI
import kotlin.math.sin

/**
 * Streams a looping C-major pentatonic melody as background music using [AudioTrack]
 * in STREAM mode — no audio asset files required.
 *
 * Lifecycle:
 *  - Call [start] when the screen becomes visible.
 *  - Call [stop] when the screen is paused or the user toggles music off.
 *
 * The music fades immediately on [stop] via [AudioTrack.setVolume]; the background
 * thread then exits within the next write-chunk (~200 ms).
 */
object MusicManager {

    private const val SAMPLE_RATE = 22050
    private const val CHUNK_MS    = 200   // write granularity — determines max stop latency

    // C major pentatonic: C5 E5 G5 A5 G5 E5, then held C5
    private val MELODY = listOf(
        523f to 480,  659f to 480,  784f to 480,
        880f to 480,  784f to 480,  659f to 480,
        523f to 960
    )

    @Volatile private var running = false
    private var bgThread: Thread?    = null
    private var bgTrack:  AudioTrack? = null

    fun start() {
        if (running) return
        running = true
        bgThread = thread(isDaemon = true, name = "EnglishQuest-BGM") {
            val minBuf = AudioTrack.getMinBufferSize(
                SAMPLE_RATE,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            )
            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(SAMPLE_RATE)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(minBuf * 4)
                .setTransferMode(AudioTrack.MODE_STREAM)
                .build()

            track.setVolume(0.22f)
            track.play()
            bgTrack = track

            val chunkSamples = SAMPLE_RATE * CHUNK_MS / 1000

            try {
                // Pre-generate note buffers once; reuse across melody loops
                val noteBuffers = MELODY.map { (freq, ms) -> sine(freq, ms) }

                while (running) {
                    for (noteBuf in noteBuffers) {
                        if (!running) break
                        var offset = 0
                        while (offset < noteBuf.size && running) {
                            val end = minOf(offset + chunkSamples, noteBuf.size)
                            track.write(noteBuf, offset, end - offset)
                            offset = end
                        }
                    }
                }
            } finally {
                track.pause()
                track.flush()
                track.release()
                bgTrack = null
            }
        }
    }

    fun stop() {
        running = false
        bgTrack?.setVolume(0f)  // silence immediately; thread drains and exits within CHUNK_MS
        bgThread = null
    }

    // ── Synthesis ─────────────────────────────────────────────────────────────

    private fun sine(freq: Float, durationMs: Int, amplitude: Double = 0.55): ShortArray {
        val n       = SAMPLE_RATE * durationMs / 1000
        val attack  = (n * 0.04).toInt().coerceAtLeast(1)
        val release = (n * 0.18).toInt().coerceAtLeast(1)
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
}
