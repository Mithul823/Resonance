package com.resonance.providers

enum class ProviderCapability {
    SEARCH,
    STREAM,
    DOWNLOAD,
    CACHE,
    METADATA,
    AUTHENTICATION,
    PLAYLIST_READ
}

data class ProviderInfo(
    val providerId: String,
    val displayName: String,
    val capabilities: Set<ProviderCapability>
)
