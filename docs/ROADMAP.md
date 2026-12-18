# Roadmap (Future Work)

> Note: Items listed here are **out of scope** for the current migration and are not delivered functionality.

## Phase 1 - Discovery & Organization
- **Search & Filter**: Full-text search by album title and grouping ID backed by Room `PagingSource`.
- **Sorting & Grouping**: User-selectable sort orders and collapsible album grouping headers.
- **User-Created Collections**: Custom playlists/collections stored in Room.

## Phase 2 - Offline & Background Sync
- **Background Refresh**: Periodic catalog sync via `WorkManager` with network constraints.
- **Richer Offline Conflict Policy**: Explicit sync-age indicators and configurable cache TTL.

## Phase 3 - Quality, Accessibility & Release Automation
- **Accessibility Audit**: Full TalkBack, focus-order, and RTL layout verification.
- **Baseline Profiles & Macrobenchmarks**: Startup and scrolling benchmarks.
- **Analytics Provider Integration**: Bind a real analytics SDK to `TrackingPort` in `TrackingModule`.
- **CI & Release Automation**: Automated `assembleRelease`, `lintRelease`, and emulator UI test pipelines.
