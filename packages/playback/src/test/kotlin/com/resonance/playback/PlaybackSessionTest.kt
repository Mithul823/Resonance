package com.resonance.playback

import com.resonance.domain.Track
import com.resonance.domain.TrackId
import com.resonance.domain.TrackMetadata
import com.resonance.domain.TrackSource
import com.resonance.domain.TrackSourceId
import com.resonance.domain.TrackSourceType
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class PlaybackSessionTest {
    @Test
    fun `playback session stores state`() {
        val track = Track(
            id = TrackId("track-1"),
            title = "Test Song",
            artists = listOf("Artist"),
            album = "Album",
            durationMs = 180000,
            metadata = TrackMetadata.Empty
        )
        val source = TrackSource(
            sourceId = TrackSourceId("source-1"),
            type = TrackSourceType.LOCAL,
            providerId = "local",
            uri = "content://media/1"
        )
        val session = PlaybackSession(
            currentTrack = track,
            currentSource = source,
            queue = listOf(track),
            positionMs = 0,
            isShuffled = false,
            repeatMode = RepeatMode.OFF
        )

        assertEquals(track, session.currentTrack)
        assertEquals(source, session.currentSource)
        assertEquals(1, session.queue.size)
    }
}
