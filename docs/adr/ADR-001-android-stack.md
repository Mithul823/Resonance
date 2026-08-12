# ADR-001: Android implementation stack

## Status
Accepted

## Context
Resonance is an Android-first music application that requires robust background playback, MediaSession integration, responsive UI, and a modular architecture that separates domain logic from platform-specific implementation.

The specification emphasizes local-first behavior, provider abstraction, future desktop/web independence at the domain layer, and a modular monorepo structure.

## Decision
The initial implementation will be an Android native application using Kotlin with a modular Gradle multi-project layout.

Key stack decisions:
- Android application shell in `apps/android/`
- Pure Kotlin JVM modules for domain and cross-cutting contracts in `packages/`
- Android-specific feature modules will be added as needed in later phases
- UI will begin with a stable Android view-based shell and standard AndroidX libraries rather than Compose, to keep the first phase focused on playback and platform interoperability
- Playback engine design will target ExoPlayer-compatible integration because of its mature background audio and MediaSession support

## Alternatives Considered
- Flutter: rejected because the specification requires native Android background playback and platform-specific audio integration.
- Jetpack Compose: deferred for later phases; initial architecture favors traditional Android view-based implementation to simplify early MediaSession and lifecycle integration.
- Media3: deferred for later phases; ExoPlayer-compatible architecture is preferred initially for stability and future upgrade paths.

## Consequences
- The app will remain Android-first while preserving a pure domain layer suitable for later cross-platform extraction.
- Future UI upgrades can introduce Compose without changing the domain or provider contracts.
- Early work can focus on background audio, provider abstractions, and testable architecture.
