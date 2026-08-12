# Resonance

Resonance is a local-first Android music player built with a modular monorepo architecture.

## Phase 0 — Specification & Architecture Foundation

This repository contains the initial project scaffold, architecture decisions, and basic build/test configuration required to begin Phase 1.

## Repository structure

- `apps/android/` — Android application shell
- `packages/domain/` — core domain models and contracts
- `packages/playback/` — playback kernel interfaces and session model
- `packages/library/` — local library abstractions
- `packages/providers/` — provider capability contracts
- `packages/source-resolver/` — source resolution abstractions
- `packages/recommendations/` — recommendation interfaces
- `packages/shared/` — shared utilities and cross-module helpers
- `docs/adr/` — architectural decision records
- `.github/workflows/` — CI configuration

## Build

Use the Gradle wrapper:

```bash
./gradlew build
```

## Testing

Run unit tests with:

```bash
./gradlew test
```

## Notes

This repository is developed according to `spec.md` and SDD principles. Significant architecture decisions are recorded under `docs/adr/`.
