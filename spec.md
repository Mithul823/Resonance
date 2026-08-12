# Resonance --- Product & Engineering Specification

**Document:** `spec.md`\
**Codename:** Resonance\
**Development model:** Agent-heavy Spec-Driven Development (SDD)\
**Initial platform:** Android\
**Product strategy:** Personal-first, public-ready\
**Repository:** Modular monorepo\
**Status:** Initial implementation specification

------------------------------------------------------------------------

## 1. Purpose

Resonance is a local-first, privacy-oriented Android music application
that unifies music available from the user's device, permitted online
audio providers, direct audio streams, personal cloud/server libraries,
and YouTube discovery/playlist metadata.

Resonance MUST provide reliable background playback, lock-screen
playback, offline-aware behavior, a unified music library, federated
search, intelligent source resolution, advanced playback controls, and
AI-assisted recommendations without making core playback dependent on a
backend or AI service.

Resonance MUST NOT circumvent provider restrictions, remove third-party
advertisements, rip protected streams, bypass DRM, extract unauthorized
audio, or manufacture playback/download/cache capabilities that a
provider does not authorize.

------------------------------------------------------------------------

## 2. Product Principles

1.  **Local-first:** Core playback, local library, playlists, history,
    favorites, and basic recommendations MUST remain usable without a
    Resonance backend.
2.  **Playback before intelligence:** AI failure MUST NOT break normal
    music playback.
3.  **Provider compliance:** Every provider MUST explicitly declare
    supported capabilities.
4.  **Offline-first UX:** Loss of network connectivity MUST degrade
    gracefully.
5.  **Unified track identity:** A song is a logical Track; playable
    locations are TrackSources.
6.  **Replaceable integrations:** External AI, metadata, storage,
    authentication, and music services MUST be accessed through
    interfaces/adapters rather than hard-coded vendor dependencies.
7.  **Privacy by default:** User behavioral data stays local unless a
    feature explicitly requires external processing.
8.  **Controlled agent autonomy:** Coding agents MUST NOT invent
    unspecified product behavior.
9.  **Test-gated development:** Mandatory milestone tests MUST pass
    before work advances.
10. **Public-ready engineering:** Personal V1 MAY be sideloaded, but
    architectural decisions SHOULD remain compatible with a future Play
    Store release.

------------------------------------------------------------------------

## 3. Goals

Resonance SHALL eventually provide:

-   local music discovery and manual file/folder import;
-   background and screen-locked playback;
-   notification, lock-screen, headset and Bluetooth controls;
-   persistent queues and playback sessions;
-   playlists, favorites, albums, artists, history and play counts;
-   federated search across enabled providers;
-   intelligent duplicate-track identification;
-   automatic and manually overridable source selection;
-   legal/free online audio provider integrations;
-   direct audio URL playback;
-   personal cloud/server provider architecture;
-   YouTube account connection for playlist discovery;
-   YouTube search;
-   compliant YouTube fallback behavior;
-   provider-authorized downloads and caching;
-   AI recommendations and natural-language playlist generation;
-   advanced audio quality and network controls;
-   equalizer and playback utilities;
-   responsive Android UI;
-   production-oriented testing, diagnostics, security and
    accessibility.

------------------------------------------------------------------------

## 4. Non-Goals / Explicit Prohibitions

Resonance V1 MUST NOT:

-   block, remove or manipulate advertisements supplied by third-party
    services;
-   extract YouTube audio into independent streams;
-   download YouTube content unless an official supported capability
    explicitly permits it;
-   bypass DRM, authentication, paywalls, geographical restrictions or
    provider limits;
-   scrape credentials or session cookies;
-   embed private API secrets in the client;
-   require a Resonance account;
-   implement in-app social networking;
-   implement lyrics;
-   implement multi-device remote playback/control;
-   require cloud synchronization;
-   silently overwrite local music metadata;
-   automatically upload listening history to a server;
-   proceed to later SDD milestones while mandatory acceptance tests are
    failing.

------------------------------------------------------------------------

## 5. Functional Domains

### 5.1 Local Library

The application MUST:

-   discover accessible music using Android-supported media APIs;
-   allow manual file and folder selection;
-   synchronize with changes to Android media storage;
-   provide manual library rescan;
-   attempt to preserve logical Track identity when files are renamed or
    moved;
-   preserve favorites, playlists, play counts and history when identity
    can be confidently maintained;
-   extract embedded metadata and artwork;
-   permit manual metadata editing;
-   support optional metadata enrichment through replaceable metadata
    providers;
-   require user approval before applying externally proposed metadata
    changes.

### 5.2 Core Playback

The player MUST support:

-   play/pause;
-   seeking;
-   next/previous;
-   queue management;
-   shuffle;
-   repeat;
-   background playback;
-   screen-locked playback;
-   lock-screen controls;
-   media notification controls;
-   Bluetooth/headset media controls;
-   persistent playback session restoration;
-   safe audio-focus handling;
-   volume ducking where appropriate;
-   configurable pause on headset/Bluetooth disconnect;
-   configurable resume after interruptions.

The complete playback session SHOULD persist:

-   logical Track;
-   chosen TrackSource;
-   queue and queue order;
-   playback position;
-   shuffle state;
-   repeat state;
-   playback speed;
-   relevant source-resolution state.

On application relaunch, the session MUST restore paused by default. An
optional setting MAY automatically resume playback.

### 5.3 Playback Utilities

V1 SHALL support:

-   sleep timer presets;
-   custom sleep timer;
-   stop after current track;
-   playback-speed control;
-   gapless playback where supported;
-   crossfade where supported;
-   multi-band equalizer;
-   equalizer presets;
-   bass boost.

Unsupported audio effects MUST degrade gracefully.

### 5.4 Library Organization

The user MUST be able to access:

-   favorites;
-   custom playlists;
-   recently played;
-   most played;
-   artists;
-   albums;
-   listening history;
-   unified library search.

### 5.5 Track Model

A logical track MUST be independent of its physical/provider source.

Conceptual model:

``` text
Track
 ├── id
 ├── title
 ├── artist(s)
 ├── album
 ├── duration
 ├── identifiers/fingerprints
 ├── explicit metadata
 └── TrackSources[]
        ├── Local
        ├── Downloaded/Cache
        ├── Personal Cloud
        ├── Online Provider
        ├── Direct Stream
        └── YouTube reference
```

Track matching MUST be confidence-based. Low-confidence matches MUST NOT
silently merge distinct songs.

### 5.6 Provider Contract

Every MusicProvider MUST declare its capabilities.

Canonical capability set:

``` text
SEARCH
STREAM
DOWNLOAD
CACHE
METADATA
AUTHENTICATION
PLAYLIST_READ
```

Providers MAY support a subset.

The application MUST NOT invoke or emulate an undeclared capability.

Provider adapters MUST expose standardized errors and capability
metadata.

### 5.7 Source Resolver

The Source Resolver SHALL select a playable TrackSource.

It MUST consider, when applicable:

-   local availability;
-   downloaded/cached availability;
-   connectivity;
-   user source preference;
-   provider capability;
-   authentication state;
-   stream quality;
-   mobile-data restrictions;
-   data-saver configuration;
-   source health;
-   explicit-content policy;
-   offline state.

Default conceptual preference SHOULD favor locally available/offline
sources when appropriate.

Users MUST have a **Play from...** override when multiple valid sources
exist.

When a source fails:

1.  retry according to provider-safe retry policy;
2.  request another compatible source;
3.  preserve playback position where technically possible;
4.  continue playback with minimal interruption;
5.  unobtrusively indicate that the source changed;
6.  interrupt the user only if recovery fails or action is required.

### 5.8 Federated Search

Search SHALL query all enabled/searchable providers concurrently where
practical.

Results SHOULD be grouped and normalized.

The system SHALL attempt to deduplicate equivalent recordings into
logical Tracks while preserving individual TrackSources.

Search failures from one provider MUST NOT invalidate successful results
from other providers.

### 5.9 Direct Streams

Users MAY add supported direct audio/stream URLs.

The system MUST validate format/protocol and MUST handle
unavailable/expired streams safely.

### 5.10 Personal Cloud / Server

The architecture MUST support future adapters for:

-   user-hosted music servers;
-   cloud storage;
-   third-party personal storage.

V1 MUST NOT require implementation of every cloud provider.

Cloud support MUST use the same TrackSource/provider abstraction.

### 5.11 YouTube Integration

YouTube integration SHALL support:

-   Google/YouTube OAuth authentication;
-   reading the user's YouTube playlists;
-   searching YouTube from Resonance.

When a YouTube-discovered item is selected:

1.  Resonance SHOULD identify the logical Track;
2.  the Source Resolver SHOULD search enabled authorized sources for a
    playable equivalent;
3.  if no alternative exists, Resonance MUST use a YouTube-supported
    playback/fallback mechanism according to the configured behavior.

Resonance MUST NOT:

-   strip YouTube advertisements;
-   extract unauthorized audio;
-   fabricate direct media URLs;
-   bypass YouTube playback restrictions.

### 5.12 Offline Behavior

Without internet, Resonance MUST retain access to:

-   local music;
-   authorized downloads;
-   valid cache;
-   locally stored playlists;
-   favorites;
-   history;
-   cached metadata;
-   locally available recommendations;
-   application settings.

Unavailable network-only tracks MUST be clearly identified.

The Source Resolver MUST automatically substitute a valid
local/downloaded/cached source when an equivalent exists.

### 5.13 Downloads & Cache

Downloads are allowed ONLY when the provider declares `DOWNLOAD`.

Caching is allowed ONLY when the provider declares `CACHE`.

The application SHALL support:

-   user-triggered downloads;
-   configurable smart caching;
-   cache size management;
-   cache clearing;
-   Wi-Fi/mobile restrictions;
-   configurable download quality.

Provider policy overrides user preference when a conflict exists.

### 5.14 Audio Quality & Network

Resonance SHALL support:

-   adaptive quality;
-   manual quality selection;
-   separate Wi-Fi/mobile quality;
-   download quality;
-   Data Saver;
-   lossless playback when source and player support it;
-   optional Wi-Fi-only streaming;
-   optional prohibition of downloads/cache over mobile data;
-   estimated streaming/download data usage.

### 5.15 Explicit Content

The application SHALL expose an explicit-content preference.

When reliable provider metadata exists:

-   AI recommendations MUST respect the setting;
-   the Source Resolver SHOULD prefer a clean equivalent when available;
-   otherwise explicit tracks SHOULD be excluded when filtering is
    enabled.

The application MUST NOT claim perfect filtering when provider metadata
is missing or unreliable.

------------------------------------------------------------------------

## 6. AI & Recommendation System

### 6.1 Architecture

AI SHALL be optional and hybrid.

Simple recommendation/ranking logic SHOULD run locally.

Complex natural-language playlist generation MAY use a configured cloud
AI provider.

If cloud AI is unavailable, disabled, offline, rate-limited or over
budget, Resonance MUST provide a reasonable local fallback.

### 6.2 Inputs

Recommendation signals MAY include:

**Explicit** - favorites; - thumbs up/down; - More like this; -
preferred genres/artists; - Familiar ↔ Discovery control; -
explicit-content preference.

**Implicit** - plays; - skips; - replays; - completion rate; -
searches; - playlist additions; - listening context; - play counts.

### 6.3 AI Playlist Generation

Users SHALL be able to create playlists through:

-   natural-language prompts;
-   presets such as Focus, Coding, Workout, Relax, Travel and Sleep;
-   duration;
-   mood;
-   activity;
-   preferred artists/genres;
-   explicit-content preference;
-   Familiar ↔ Discovery balance.

The recommender MAY discover tracks across all enabled searchable
providers.

Before finalizing an AI playlist, the system MUST verify playability
through the Source Resolver.

### 6.4 Explainability & Feedback

Recommendations SHOULD expose concise reasons for selection.

Users SHALL be able to provide explicit feedback.

Feedback SHALL become a future personalization signal.

AI-generated explanations MUST NOT fabricate unavailable listening
history or provider metadata.

------------------------------------------------------------------------

## 7. Privacy

Resonance is local-first.

By default, the following SHOULD remain on-device:

-   listening history;
-   favorites;
-   skips/replays;
-   search history;
-   play counts;
-   recommendation preferences;
-   AI prompt history.

External processing MUST use the minimum information necessary.

The user MUST be able to:

-   disable listening history;
-   clear listening history;
-   clear search history;
-   clear AI history;
-   manage/disconnect providers;
-   clear cache/downloads;
-   delete locally stored personal application data.

Optional analytics/crash reporting MUST be disabled by default.

------------------------------------------------------------------------

## 8. Security

Resonance MUST implement:

-   OAuth best practices, including PKCE where applicable;
-   minimum necessary OAuth scopes;
-   secure token storage using platform-supported secure mechanisms;
-   token revocation/disconnect;
-   safe secret management;
-   sanitized logs;
-   secure transport;
-   dependency review and updates;
-   separation of public client configuration from server secrets.

Resonance MUST NOT:

-   commit secrets/tokens/API credentials to Git;
-   log OAuth tokens;
-   log sensitive authorization headers;
-   place backend private keys in the APK;
-   expose secrets through diagnostics;
-   trust provider responses without validation.

Security-sensitive architectural changes require approval and an ADR.

------------------------------------------------------------------------

## 9. UX / UI

### 9.1 Direction

UI SHALL be Spotify-inspired in interaction familiarity but MUST NOT
copy Spotify branding, proprietary artwork, trademarks or exact
proprietary screens.

Primary visual direction:

-   dark-first;
-   artwork-focused;
-   persistent mini-player;
-   premium transitions;
-   responsive layouts.

### 9.2 Primary Navigation

``` text
Home | Explore | Library | AI | Profile/Settings
```

### 9.3 Home

Home MAY dynamically rank:

-   recently played;
-   continue listening;
-   favorites/playlists;
-   recommendations;
-   contextual sections;
-   Made for You;
-   activity/mood collections.

Initial ranking MAY be deterministic before enough personalization data
exists.

### 9.4 Motion

The UI SHOULD support:

-   mini-player → full-player transitions;
-   smooth queue interactions;
-   artwork/background transitions;
-   gesture-driven player interactions;
-   loading skeletons;
-   polished loading/error states;
-   micro-interactions.

Motion MUST:

-   respect reduced-motion accessibility preferences;
-   degrade gracefully;
-   never compromise playback stability or critical UI responsiveness.

### 9.5 Responsive Design

V1 SHALL support:

-   Android phones;
-   portrait/landscape where appropriate;
-   tablets;
-   foldables.

Domain/provider/player logic MUST NOT depend directly on a specific
screen form factor.

------------------------------------------------------------------------

## 10. Accessibility

Accessibility is an acceptance requirement.

Critical flows MUST support:

-   TalkBack semantics;
-   meaningful accessibility labels;
-   logical focus/navigation order;
-   scalable text;
-   adequate touch targets;
-   sufficient contrast;
-   non-color-only status communication;
-   reduced motion.

Critical accessibility flows MUST be tested before milestone completion.

------------------------------------------------------------------------

## 11. Persistence & Future Sync

V1 is local-first and requires no Resonance account.

Persistent entities MUST use stable identifiers where practical so
future cloud synchronization can be added without replacing the domain
model.

Future sync MAY include:

-   library state;
-   playlists;
-   history;
-   preferences;
-   recommendation profile.

Future multi-device remote playback/control is explicitly outside V1 but
MUST NOT be made impossible by unnecessary coupling.

------------------------------------------------------------------------

## 12. Diagnostics & Observability

Resonance SHALL provide local developer diagnostics capable of showing,
where appropriate:

-   current logical Track;
-   active TrackSource;
-   Source Resolver decision;
-   playback state;
-   queue state;
-   provider health;
-   provider capability state;
-   authentication state without secrets;
-   cache state;
-   network state;
-   database health;
-   recent sanitized errors.

Production telemetry/crash reporting MUST be opt-in until public-release
requirements change.

------------------------------------------------------------------------

## 13. Performance Requirements

Exact numerical budgets SHALL be finalized through an ADR after the
technology stack is benchmarked on representative hardware.

The project MUST define measurable budgets for:

-   cold/warm startup;
-   local library display;
-   database queries;
-   local search;
-   player startup;
-   frame responsiveness;
-   memory usage;
-   battery/background usage;
-   large-library behavior;
-   cache operations.

Provider/network latency MUST be measured separately from
application-controlled latency.

Performance regression tests SHOULD cover critical paths where
practical.

------------------------------------------------------------------------

## 14. Repository & Documentation

Resonance SHALL begin as a modular monorepo.

Recommended logical structure (exact technology-specific names MAY
change through ADR):

``` text
resonance/
├── spec.md
├── README.md
├── docs/
│   ├── architecture/
│   ├── adr/
│   ├── security/
│   └── testing/
├── apps/
│   └── android/
├── packages/
│   ├── domain/
│   ├── playback/
│   ├── library/
│   ├── providers/
│   ├── source-resolver/
│   ├── recommendations/
│   └── shared/
├── services/
│   └── optional-backend/
├── tests/
└── tooling/
```

Module boundaries MUST be explicit enough that components can be
extracted later.

------------------------------------------------------------------------

## 15. SDD Governance

### 15.1 Sources of Truth

1.  `spec.md` --- required system behavior.
2.  ADRs --- rationale for significant technical decisions.
3.  automated tests --- executable verification of requirements.

### 15.2 Normative Language

-   **MUST / MUST NOT:** mandatory.
-   **SHOULD / SHOULD NOT:** expected unless an approved reason exists.
-   **MAY:** optional.

### 15.3 Agent Authority

Coding agents MAY:

-   make small reversible implementation choices;
-   refactor without altering behavior;
-   select minor internal naming/details consistent with repository
    conventions.

Coding agents MUST NOT independently:

-   invent product behavior;
-   expand product scope;
-   weaken security/privacy;
-   add major providers;
-   introduce significant infrastructure;
-   change domain contracts;
-   change milestone acceptance criteria;
-   bypass failing mandatory tests.

Ambiguities affecting these areas MUST be surfaced for human approval.

### 15.4 ADR Requirement

An ADR MUST be created for significant decisions including:

-   Android/UI framework;
-   playback engine;
-   database;
-   dependency injection architecture;
-   provider interface design;
-   source-matching strategy;
-   backend framework;
-   cloud AI integration;
-   authentication architecture;
-   synchronization architecture;
-   significant security decisions.

------------------------------------------------------------------------

# 16. Product Release Roadmap

## MVP --- Personal Local Music Player

Goal: prove the playback foundation before integrating external
providers or AI.

Includes:

-   Android application shell;
-   local media discovery;
-   manual file/folder selection;
-   library;
-   basic metadata/artwork;
-   play/pause/seek/next/previous;
-   queue;
-   shuffle/repeat;
-   background playback;
-   screen-lock playback;
-   notification/lock-screen controls;
-   Bluetooth/headset controls;
-   audio focus;
-   session persistence;
-   favorites;
-   basic playlists;
-   history/recently played;
-   offline operation;
-   baseline accessibility;
-   developer diagnostics.

**MVP Exit Criterion:** Resonance functions reliably as the user's daily
local Android music player.

## V1 --- Unified Music Platform

Adds:

-   Track/TrackSource model;
-   provider framework;
-   Source Resolver;
-   direct audio streams;
-   at least one permitted online provider;
-   federated search;
-   duplicate-track matching;
-   automatic source fallback;
-   downloads/cache where authorized;
-   advanced network/quality controls;
-   YouTube OAuth;
-   YouTube playlist retrieval;
-   YouTube search;
-   compliant YouTube fallback;
-   automatic local library synchronization;
-   metadata enrichment;
-   responsive tablet/foldable support;
-   advanced playback utilities;
-   equalizer;
-   full privacy/security controls.

**V1 Exit Criterion:** Multiple authorized sources behave as one
resilient music library without violating provider capability
restrictions.

## V1.x --- Intelligence

Adds:

-   local recommendation baseline;
-   hybrid AI provider abstraction;
-   natural-language playlist generation;
-   presets/context controls;
-   Familiar ↔ Discovery control;
-   explainable recommendations;
-   thumbs up/down and More like this;
-   personalization feedback;
-   graceful local AI fallback;
-   advanced Home ranking.

**V1.x Exit Criterion:** AI improves discovery without becoming a
dependency of playback.

## Future

Potential features:

-   app accounts;
-   encrypted cloud sync;
-   multi-device history/library;
-   remote playback control;
-   playback transfer;
-   additional cloud-storage providers;
-   desktop/web clients;
-   advanced personalization;
-   device-specific EQ profiles;
-   lyrics through appropriately licensed providers;
-   public monetization model if ever required.

------------------------------------------------------------------------

# 17. Engineering Implementation Phases

Product releases describe what users receive. The following phases
describe the order in which engineering MUST proceed.

## Phase 0 --- Specification & Architecture Foundation

### Objectives

-   establish repository;
-   commit `spec.md`;
-   establish ADR process;
-   select technology stack through evidence/ADRs;
-   define module boundaries;
-   define testing strategy;
-   define security baseline;
-   configure CI.

### Required ADRs

At minimum:

1.  Android framework/UI architecture.
2.  Media playback engine/background service strategy.
3.  Local database.
4.  state-management/dependency-injection approach.
5.  module/package boundaries.

### Acceptance Gate

-   repository builds;
-   lint/static checks execute;
-   tests execute in CI;
-   no committed secrets;
-   architecture boundaries documented;
-   first ADRs approved.

------------------------------------------------------------------------

## Phase 1 --- Playback Kernel

### Objectives

Build the smallest reliable player before building the full UI.

Implement:

-   playback state machine;
-   single local audio playback;
-   pause/resume;
-   seek;
-   next/previous abstraction;
-   Android background media service;
-   media session;
-   notification;
-   lock-screen controls;
-   audio focus;
-   headset/Bluetooth controls.

### Mandatory Tests

-   player state transitions;
-   pause/resume;
-   seeking;
-   audio-focus events;
-   background playback;
-   media-control commands;
-   interruption behavior.

### Gate

A local track MUST continue playing with the screen locked and
application UI backgrounded.

------------------------------------------------------------------------

## Phase 2 --- Local Library & Persistence

### Objectives

Implement:

-   Android media discovery;
-   manual file/folder import;
-   Track domain entity;
-   Local TrackSource;
-   metadata/artwork;
-   database;
-   favorites;
-   playlists;
-   history;
-   play counts;
-   queue persistence;
-   session restoration;
-   local search.

### Tests

-   database CRUD;
-   migrations;
-   library indexing;
-   duplicate indexing prevention;
-   queue restoration;
-   history;
-   playlist membership;
-   large-library behavior.

### Gate

The app MUST operate as a complete offline local music player.

------------------------------------------------------------------------

## Phase 3 --- Player UX

### Objectives

Build:

-   Home;
-   Library;
-   Explore shell;
-   player;
-   mini-player;
-   queue UI;
-   settings;
-   Profile/Settings shell;
-   responsive navigation;
-   polished motion;
-   accessibility semantics.

### Gate

Critical playback/library flows MUST pass UI and TalkBack accessibility
tests.

------------------------------------------------------------------------

## Phase 4 --- Provider Framework

### Objectives

Introduce:

-   MusicProvider interface;
-   ProviderCapability model;
-   standardized provider errors;
-   authentication abstraction;
-   TrackSource normalization;
-   provider registry.

Build mock providers before real providers.

### Mandatory Contract Tests

Every provider implementation MUST pass the same capability contract
suite.

### Gate

A mock STREAM-only provider MUST be incapable of being called for
DOWNLOAD/CACHE operations.

------------------------------------------------------------------------

## Phase 5 --- Source Resolver & Unified Tracks

### Objectives

Implement:

-   source selection policy;
-   manual Play from...;
-   track matching;
-   confidence scoring;
-   duplicate normalization;
-   source fallback;
-   offline substitution.

### Tests

Cover:

-   local preferred when appropriate;
-   offline behavior;
-   failed-source fallback;
-   manual override;
-   capability restrictions;
-   ambiguous matching;
-   explicit-content filtering.

### Gate

A logical Track with multiple sources MUST remain playable when one
eligible source fails and another valid source exists.

------------------------------------------------------------------------

## Phase 6 --- Direct Streams & First Online Provider

### Objectives

Implement:

-   direct URL validation/playback;
-   one legal/free provider adapter;
-   provider search;
-   federated search foundation;
-   remote streaming.

### Gate

Failure of the online provider MUST NOT break local playback or other
search results.

------------------------------------------------------------------------

## Phase 7 --- Downloads, Cache & Network Policy

### Objectives

Implement:

-   authorized downloads;
-   smart cache;
-   cache eviction;
-   quality policy;
-   Data Saver;
-   Wi-Fi-only options;
-   mobile-data restrictions;
-   usage estimates.

### Security/Compliance Gate

DOWNLOAD/CACHE MUST be impossible unless provider capabilities authorize
the operation.

------------------------------------------------------------------------

## Phase 8 --- YouTube Integration

### Objectives

Implement:

-   Google OAuth;
-   secure token storage;
-   disconnect/revoke;
-   playlist retrieval;
-   YouTube search;
-   conversion of discovered media into logical Track candidates;
-   Source Resolver lookup;
-   compliant fallback.

### Mandatory Security Tests

-   tokens never logged;
-   secrets absent from repository;
-   minimum scopes;
-   logout/disconnect clears/revokes credentials as designed.

### Compliance Gate

No code path may perform unauthorized YouTube audio extraction, ad
removal or protected-media downloading.

------------------------------------------------------------------------

## Phase 9 --- Advanced Audio

### Objectives

Implement:

-   sleep timer;
-   stop after track;
-   playback speed;
-   crossfade where supported;
-   gapless playback;
-   EQ presets;
-   manual multi-band EQ;
-   bass boost.

### Gate

Unsupported device/source capabilities MUST degrade gracefully without
crashing or corrupting playback state.

------------------------------------------------------------------------

## Phase 10 --- AI Recommendation Foundation

### Objectives

Implement local recommender first.

Signals:

-   history;
-   favorites;
-   skips;
-   replay/completion;
-   artists/genres;
-   explicit feedback.

Implement:

-   deterministic/rule-based recommendation baseline;
-   Familiar ↔ Discovery control;
-   recommendation explanation model;
-   feedback storage.

### Gate

Recommendations MUST work without internet/cloud AI.

------------------------------------------------------------------------

## Phase 11 --- AI Playlist Generation

### Objectives

Implement:

-   AIProvider abstraction;
-   optional cloud LLM provider;
-   natural-language prompts;
-   presets;
-   duration/mood/activity controls;
-   explicit-content constraints;
-   cross-provider discovery;
-   Source Resolver verification;
-   local fallback.

### Gate

Disconnecting cloud AI MUST NOT disable playlist generation entirely.

------------------------------------------------------------------------

## Phase 12 --- Metadata Intelligence & Library Resilience

### Objectives

Implement:

-   automatic media change detection;
-   moved/renamed file identity preservation;
-   metadata provider abstraction;
-   metadata suggestions;
-   approval UI;
-   artwork enrichment.

### Gate

External metadata MUST NOT overwrite user/local metadata without
approval.

------------------------------------------------------------------------

## Phase 13 --- Hardening & Public-Readiness

### Objectives

-   performance budgets;
-   profiling;
-   battery/background optimization;
-   large-library testing;
-   network chaos/failure testing;
-   provider outage testing;
-   accessibility audit;
-   dependency/security audit;
-   privacy review;
-   database migration tests;
-   crash recovery;
-   optional telemetry integration disabled by default.

### Gate

All mandatory test suites pass and no unresolved critical/high security
defect remains.

------------------------------------------------------------------------

# 18. Test Strategy

Required test categories:

1.  Unit tests.
2.  Domain/state-machine tests.
3.  Database/migration tests.
4.  Provider contract tests.
5.  Source Resolver tests.
6.  Integration tests.
7.  UI tests.
8.  Accessibility tests.
9.  Offline/network-failure tests.
10. Background playback tests.
11. Security tests.
12. Regression tests.
13. Performance benchmarks where practical.

A milestone MUST NOT be marked complete when its mandatory tests fail.

Critical production bugs MUST receive a regression test when reasonably
automatable.

------------------------------------------------------------------------

# 19. Definition of Done

A requirement is done only when:

-   implementation satisfies the specification;
-   mandatory automated tests pass;
-   relevant manual device tests pass;
-   accessibility requirements pass where applicable;
-   diagnostics contain no sensitive data;
-   documentation is updated;
-   required ADR exists;
-   no provider policy/capability rule is violated;
-   no new unresolved high-severity security issue is introduced.

------------------------------------------------------------------------

# 20. Initial Acceptance Scenarios

### AC-01 Background Playback

Given a local song is playing, when the user locks the screen, playback
continues and media controls remain available.

### AC-02 Session Restoration

Given a queue and partially played track exist, when Resonance is
relaunched, the queue and position restore while playback remains paused
unless auto-resume is enabled.

### AC-03 Offline Substitution

Given an online TrackSource is unavailable but an equivalent local
source exists, when the device becomes offline, the Source Resolver
selects the valid local source.

### AC-04 Provider Capability Enforcement

Given a provider declares STREAM but not DOWNLOAD, no UI/domain/service
code may successfully request a download from that provider.

### AC-05 Source Failure

Given the active source fails and another authorized source exists,
playback recovers through the Source Resolver with minimal interruption.

### AC-06 YouTube Discovery

Given the user authenticates with appropriate scopes, Resonance can
display the user's YouTube playlists and perform YouTube search.

### AC-07 YouTube Compliance

No acceptance scenario requires ad blocking, audio extraction, DRM
circumvention or unauthorized downloading.

### AC-08 AI Offline Fallback

Given cloud AI is unavailable, the user can still request a playlist and
receive a locally generated result based on available data.

### AC-09 Explicit Content

Given explicit filtering is enabled and reliable metadata exists,
recommendation and source-selection logic excludes explicit versions or
selects a clean equivalent where possible.

### AC-10 Privacy Deletion

Given local history exists, when the user requests deletion, Resonance
removes the selected local history according to the documented data
model.

------------------------------------------------------------------------

# 21. First Development Target

The first implementation target is **not the complete application**.

The coding agent MUST begin with:

``` text
Phase 0
   ↓
Phase 1: Playback Kernel
   ↓
Phase 2: Local Library
   ↓
Phase 3: Player UX
   ↓
MVP RELEASE
```

Only after the MVP behaves reliably as a local Android music player
SHOULD development proceed to provider aggregation, YouTube and AI.

This ordering is intentional. Background media playback, persistent
state and local-library correctness are foundational dependencies.
Building AI or multi-provider discovery before these foundations are
stable would increase integration risk without validating the core
product.

------------------------------------------------------------------------

# 22. Specification Change Process

When a new requirement appears:

1.  determine whether it changes product behavior;
2.  update `spec.md` before implementation;
3.  identify affected acceptance criteria;
4.  update/add tests;
5.  create/update an ADR if architecture is materially affected;
6.  implement only after the specification change is approved.

The implementation MUST NOT become the undocumented source of product
truth.

------------------------------------------------------------------------

**End of initial Resonance specification.**
