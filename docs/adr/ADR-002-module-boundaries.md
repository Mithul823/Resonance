# ADR-002: Modular monorepo boundaries

## Status
Accepted

## Context
The specification requires explicit module boundaries and a modular monorepo capable of separating playback, library, provider, resolver, and recommendation logic.

## Decision
The repository uses a modular Gradle layout with the following high-level packages:

- `apps/android/` — Android application shell
- `packages/domain/` — core track and identity models
- `packages/playback/` — playback session and player kernel contracts
- `packages/library/` — local media discovery and library contracts
- `packages/providers/` — provider capability contracts and service adapters
- `packages/source-resolver/` — source selection and resolver contracts
- `packages/recommendations/` — recommendation and AI-related interfaces
- `packages/shared/` — shared utilities and cross-module helpers

Each package will expose interfaces and models; implementation details may be added to Android-specific or provider-specific modules later.

## Consequences
- Domain logic remains independent from Android platform concerns.
- Individual packages can be tested in isolation.
- Future provider, AI, and playback engine implementations can be added without changing core contracts.
