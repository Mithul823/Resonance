package com.resonance.domain

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class TrackTest {
    @Test
    fun `track preserves metadata and identifiers`() {
        val metadata = TrackMetadata(
            fingerprints = listOf("fp-1", "fp-2"),
            artworkUri = "content://artwork/123",
            additionalFields = mapOf("genre" to "rock")
        )
        val track = Track(
            id = TrackId("track-1"),
            title = "Test Song",
            artists = listOf("Artist"),
            album = "Test Album",
            durationMs = 180000,
            metadata = metadata
        )

        assertEquals("track-1", track.id.value)
        assertEquals("Test Song", track.title)
        assertEquals(1, track.artists.size)
        assertEquals("rock", track.metadata.additionalFields["genre"])
    }
}
