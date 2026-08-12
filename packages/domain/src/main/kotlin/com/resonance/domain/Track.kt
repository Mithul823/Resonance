package com.resonance.domain

data class Track(
    val id: TrackId,
    val title: String,
    val artists: List<String>,
    val album: String?,
    val durationMs: Long?,
    val metadata: TrackMetadata = TrackMetadata.Empty
)

data class TrackId(val value: String)

data class TrackMetadata(
    val fingerprints: List<String> = emptyList(),
    val artworkUri: String? = null,
    val additionalFields: Map<String, String> = emptyMap()
) {
    companion object {
        val Empty = TrackMetadata()
    }
}
