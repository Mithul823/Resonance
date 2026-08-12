package com.resonance.playback

import com.resonance.domain.Track
import com.resonance.domain.TrackSource

data class PlaybackSession(
    val currentTrack: Track?,
    val currentSource: TrackSource?,
    val queue: List<Track>,
    val positionMs: Long,
    val isShuffled: Boolean,
    val repeatMode: RepeatMode
)

enum class RepeatMode {
    OFF,
    ONE,
    ALL
}
