package com.resonance.domain

enum class TrackSourceType {
    LOCAL,
    DOWNLOADED,
    PERSONAL_CLOUD,
    ONLINE_PROVIDER,
    DIRECT_STREAM,
    YOUTUBE_REFERENCE
}

data class TrackSource(
    val sourceId: TrackSourceId,
    val type: TrackSourceType,
    val providerId: String,
    val uri: String,
    val quality: TrackSourceQuality = TrackSourceQuality.DEFAULT
)

data class TrackSourceId(val value: String)

data class TrackSourceQuality(val label: String) {
    companion object {
        val DEFAULT = TrackSourceQuality("default")
    }
}
