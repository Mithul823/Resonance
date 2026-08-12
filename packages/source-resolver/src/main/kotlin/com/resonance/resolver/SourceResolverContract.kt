package com.resonance.resolver

import com.resonance.domain.Track
import com.resonance.domain.TrackSource

interface SourceResolver {
    fun resolvePreferredSource(track: Track, availableSources: List<TrackSource>): TrackSource?
}
