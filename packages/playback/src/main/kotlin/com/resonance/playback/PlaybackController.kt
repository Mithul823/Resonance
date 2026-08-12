package com.resonance.playback

import com.resonance.domain.Track
import com.resonance.domain.TrackSource

interface PlaybackController {
    fun play(track: Track, source: TrackSource)
    fun pause()
    fun seek(positionMs: Long)
    fun next()
    fun previous()
    fun setQueue(queue: List<Track>)
    fun setShuffle(enabled: Boolean)
    fun setRepeat(mode: RepeatMode)
    fun getSession(): PlaybackSession
}
