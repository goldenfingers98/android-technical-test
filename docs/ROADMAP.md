# Roadmap (Future Work)

> Note: Items listed here are **out of scope** for the current migration and are not delivered functionality.

## Phase 1 - Discovery & Organization
- **Tracks Grouped by Album**: Dedicated album-grouped views (album headers/cards expanding or navigating to their constituent `Track` list) backed by Room queries on `albumId`.
- **Search & Filter**: Full-text search by track title and `albumId` backed by Room `PagingSource`.
- **Sorting & User-Created Collections**: User-selectable sort orders and custom playlists/collections stored in Room.
- **Unavailable Favorites State**: Retain favorite tracks that are removed from the remote catalog
  instead of deleting them, marking them as "no longer available" with a disabled visual theme.

## Phase 2 - Kotlin Multiplatform (KMP) & iOS Reusability
- **Shared Core Across Platforms**: Because `:domain:*` and `:application:*` are pure Kotlin/JVM modules with zero Android/Compose/Room/Ktor imports, they can be converted directly to KMP `commonMain` modules and shared with iOS (SwiftUI or Compose Multiplatform).
- **Ktor & Koin for Future-Proof KMP**:
  - **Ktor Client** (`:infrastructure:http-client`) already abstracts the HTTP engine (`OkHttp` on Android, `Darwin` on iOS) while sharing `ContentNegotiation`, `HttpTimeout`, and `Logging` in `commonMain`.
  - **Koin + Koin Compiler Plugin** (`@Single`, `@Factory`, `@KoinViewModel`, `@Configuration`) works identically across KMP targets, allowing the entire DI graph to be reused on iOS without rewriting service locators.
- **Room KMP & Paging**: Room 2.8+ with `BundledSQLiteDriver` and `androidx.paging:paging-common`
  are already KMP-ready, enabling `TrackDao` and `TrackLocalDataSourceImpl` to move to `commonMain`.

## Phase 3 - Offline Sync, Quality & Release Automation
- **Background Refresh**: Periodic catalog sync via `WorkManager` with network constraints.
- **Richer Offline Conflict Policy**: Explicit sync-age indicators and configurable cache TTL.
- **Accessibility Audit**: Full TalkBack, focus-order, and RTL layout verification.
- **Baseline Profiles & Macrobenchmarks**: Startup and scrolling benchmarks.
- **Analytics Provider Integration**: Bind a real analytics SDK to `TrackingPort` in `TrackingModule`.
- **CI & Release Automation**: Automated `assembleRelease`, `lintRelease`, and emulator UI test pipelines.
