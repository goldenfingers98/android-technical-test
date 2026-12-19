# MIGRATION_PLAN.md

> Companion file: [`../AGENTS.md`](../AGENTS.md) holds the agent rules (architecture, coding, testing, Graphify, workflow, definition of done). It is delivered separately and is copied to the TARGET root in chunk C-01.

## 1. Findings summary

### 1.1 Reference project findings: TaskMaster-KMP

**Reference inspected:**
- Graph: `~/Desktop/TaskMaster-KMP/graphify-out/graph.json` and `GRAPH_REPORT.md`
- Agent instructions: `~/Desktop/TaskMaster-KMP/AGENTS.md`
- Version catalog: `~/Desktop/TaskMaster-KMP/gradle/libs.versions.toml`
- Confirming files:
  - `domain/tasks/tasks-core/.../TaskRepositoryPort.kt`
  - `infrastructure/tasks/tasks-data/.../TaskRepositoryAdapter.kt`
  - `application/tasks/.../TasksUseCaseModule.kt`
  - `domain/tasks/tasks-core/.../TasksDomainModule.kt`
  - `infrastructure/tasks/tasks-data/.../TaskDataModule.kt`
  - `infrastructure/tasks/tasks-local-datasource/.../LocalDataSourceModule.kt`
  - `presentation/ui-kit/.../ListDetailScene.kt`
  - `app-launcher/androidApp/.../TaskMasterApplication.kt`
  - `app-launcher/androidApp/.../MainActivity.kt`

#### Architecture and package pattern

TaskMaster-KMP is arranged by **hexagonal layer first**, then feature:

```text
domain/
  domain-common/
  tasks/
    tasks-model/
    tasks-core/
application/
  tasks/
infrastructure/
  tasks/
    tasks-data/
    tasks-local-datasource/
presentation/
  ui-kit/
  tasks/
    tasks-presenter/
    tasks-ui/
app-launcher/
  androidApp/
  composeApp/
```

The package convention mirrors this structure:

```text
tn.ksoftwares.taskmaster.domain...
tn.ksoftwares.taskmaster.application...
tn.ksoftwares.taskmaster.infrastructure...
tn.ksoftwares.taskmaster.presenter...
tn.ksoftwares.taskmaster.ui...
```

The most relevant Graphify nodes are:

- `TaskRepositoryPort`
- `TaskRepositoryAdapter`
- `TasksUseCaseModule`
- `TasksDomainModule`
- `TaskDataModule`
- `LocalDataSourceModule`
- `TasksViewModelModule`
- `ResourceState`
- `StableLazyPagingItems`
- `ListDetailScene`
- `NavigationModule`
- `TaskMasterApplication`

The graph reports no import cycles, which is a required property to preserve in TARGET.

#### Dependency injection

REFERENCE uses **Koin annotations plus the Koin compiler plugin**:

- Module classes are annotated with `@Module` and `@ComponentScan`.
- Implementations use annotations such as `@Single(binds = [Port::class])`.
- Explicit providers such as Room database and DAO providers use `@Single`.
- The Koin compiler plugin is declared as `io.insert-koin.compiler.plugin`.

Examples:

```kotlin
@Module
@ComponentScan
class TasksUseCaseModule
```

```kotlin
@Single(binds = [TaskRepositoryPort::class])
class TaskRepositoryAdapter(...) : TaskRepositoryPort
```

TARGET will follow this model rather than using manual providers, factories, casts, service locators, or global singletons.

#### Paging

REFERENCE exposes pagination at domain-port level:

```kotlin
fun getAvailableTasks(): Flow<PagingData<Task>>
```

and delegates it through an Infrastructure adapter. The Graphify report identifies `StableLazyPagingItems`, `buildPagingFlow`, and paging-related ViewModels as central patterns.

TARGET will expose:

```kotlin
fun observeTracks(): Flow<PagingData<Track>>
```

from the domain repository port and will source paging from Room.

#### Navigation and adaptive list-detail

REFERENCE uses Navigation 3 and an adaptive list-detail scene. Its `ListDetailScene` chooses a two-pane layout only when the window meets expanded width and height breakpoints. Otherwise Navigation 3 behaves as a normal single-pane navigation stack.

TARGET will adopt this behavior with typed Navigation 3 keys:

```kotlin
@Serializable
data object TrackListDestination

@Serializable
data class TrackDetailDestination(val trackId: Long)
```

#### Testing style

The graph identifies fake repositories such as `FakeTagRepository`, plus domain validator/service tests and presenter/ViewModel tests. The intended testing conventions to carry forward are:

- Fakes preferred over mocks.
- Coroutine tests with `runTest`.
- Flow assertions with Turbine.
- Domain ports tested independently of Android framework classes.
- Paging tested with `PagingData` collection helpers.
- ViewModels tested through state transitions, not implementation details.

#### Reference agent guidance

`~/Desktop/TaskMaster-KMP/AGENTS.md` is focused on Graphify workflow:

1. Query Graphify before raw source searching.
2. Use `graphify path` for relationships and `graphify explain` for a focused concept.
3. Treat Graphify output changes as expected.
4. Refresh Graphify after code changes with `graphify update .`.
5. Do not dismiss graph changes as churn.

TARGET's `../AGENTS.md` retains these rules and adds Android-specific architecture, testing, migration, and release-gate rules.

---

### 1.2 Source inventory

**SOURCE:** `/home/kaltoros/Desktop/Wevioo technical assesment/android-technical-test`

Current modules:

```text
:app
:data
```

Current primary files:

```text
app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/
  AlbumsViewModel.kt
  MainActivity.kt
  DetailsActivity.kt
  PhotoApp.kt
  di/AppDependenciesProvider.kt
  ui/AlbumsScreen.kt
  ui/AlbumItem.kt
  utils/AnalyticsHelper.kt

data/src/main/java/fr/leboncoin/data/
  di/DataModule.kt
  network/api/AlbumApiService.kt
  network/model/AlbumDto.kt
  repository/AlbumRepository.kt
```

Current app behavior:

- Fetches album-like records from a remote JSON endpoint.
- Displays a single list.
- Opens a placeholder detail activity.
- Uses Retrofit and OkHttp.
- Uses manual dependency construction.
- Does not persist fetched data.
- Has no favorites implementation.
- Has no real detail data handoff.
- Has no meaningful unit test coverage.

### 1.3 README comparison

The actual SOURCE README at:

`/home/kaltoros/Desktop/Wevioo technical assesment/android-technical-test/README.md`

matches the embedded assignment materially. It includes the French and English versions of the same requirements. It does not enumerate R-01 through R-18 itself, but it contains all corresponding requirements.

For this plan, **R-18** means the documented bonus requirement: a roadmap for future evolutions.

---

### 1.4 SOURCE versus assignment gap analysis

| Requirement | Source status | Evidence / gap |
|---|---:|---|
| R-01 Android, min API 24 | Partially satisfies | `app` has `minSdk = 24`; build setup is inconsistent because `:data` uses `compileSdk = 35` while `:app` uses 36. |
| R-02 Offline persistence | Does not satisfy | Repository calls Retrofit directly; no Room/database/cache. |
| R-03 Improve relevant code | Partially satisfies | Source has partial edits but retains major traps and placeholder code. |
| R-04 Find and fix bugs | Does not satisfy | `BUGS.md` claims fixes, but actual code still contains many defects. |
| R-05 Persisted favorites | Does not satisfy | No favorite model, storage, UI, or use case. |
| R-06 Detail screen | Does not satisfy | `DetailsActivity` is a static "work in progress" image and receives no Album ID. |
| R-07 Library choice | Satisfies | It uses Kotlin/Compose, but TARGET will replace several choices. |
| R-08 Git/`master` branch current | Partially satisfies | Source is Git-backed, but SOURCE working tree is dirty. TARGET must maintain its `master` branch. |
| R-09 Architecture document | Partially satisfies | `BUGS.md` references absent docs; no verified `ARCHITECTURE.md` was found. |
| R-10 Architecture | Does not satisfy | Two modules only; app depends directly on data implementation; no domain/application boundaries. |
| R-11 Find/fix bugs | Does not satisfy | See B-01 through B-17 verification below. |
| R-12 Multi-modular | Partially satisfies | Has `:app` and `:data`, but not meaningful hexagonal modularization. |
| R-13 Patterns, performance, DI, tests, justifications | Does not satisfy | Manual DI, no paging, no persistence, weak tests, no complete justification. |
| R-14 Unit tests | Does not satisfy | Only `ExampleUnitTest.addition_isCorrect`. |
| R-15 No systematic crashes | Partially satisfies | App may start, but failed networking silently gives an empty experience and the configuration/lifecycle design is unsafe. |
| R-16 Configuration changes | Does not satisfy | `GlobalScope`, replay-less `SharedFlow`, and UI-triggered loading are unsafe on rotation. |
| R-17 Justifications | Does not satisfy | No confirmed architecture document with alternatives/justifications. |
| R-18 Evolution roadmap | Does not satisfy | `ROADMAP.md` is referenced in `BUGS.md` but was not found. |

---

### 1.5 Bug-ledger verification against actual SOURCE code

The SOURCE ledger claims all bugs are fixed, but the code shows otherwise.

| Ledger ID | Original SOURCE issue                                                                                                          | TARGET response                                                                         |
|-----------|---------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------|
| B-01      | Obsolete catalog endpoint and legacy Retrofit network layer.                                                                    | Use Ktor with the GitHub Pages catalog endpoint.                                         |
| B-02      | `GlobalScope` allows work to outlive its ViewModel.                                                                             | Use `viewModelScope` and structured suspend calls.                                      |
| B-03      | `LaunchedEffect` triggers initial loading from the composable.                                                                  | Start initial refresh in `TrackListViewModel.init`; observe Room as the UI source.       |
| B-04      | Concurrent refreshes can race and update UI state out of order.                                                                 | Keep one `refreshJob` and cancel the previous refresh.                                  |
| B-05      | Duplicate launcher/detail Activity setup.                                                                                      | Keep one `MainActivity` and use typed Navigation 3 `TrackDetailDestination`.            |
| B-06      | Favorites are not persisted locally.                                                                                            | Persist `TrackEntity.isFavorite` and reconcile transactionally.                        |
| B-07      | Exceptions are swallowed, hiding errors and cancellation.                                                                       | Expose explicit stale/error states and retryable UI behavior.                           |
| B-08      | HTTP logging is enabled in the wrong build variant.                                                                             | Enable Ktor logging only in debug builds.                                                |
| B-09      | Fake analytics retains context and writes preferences.                                                                          | Use tracking ports with debug logging and a release no-op adapter.                     |
| B-10      | Caller modifiers are reused on nested composables.                                                                              | Consume each external modifier once at its public composable root.                      |
| B-11      | Coil image requests add a custom `User-Agent`.                                                                                  | Use Coil's Ktor fetcher defaults without an app-defined header.                         |
| B-12      | Hard-coded labels conflate the Album ID with the Album Grouping ID.                                                             | Use resource-backed labels that distinguish `id` from `albumId`.                         |
| B-13      | Release shrinking is not verified.                                                                                              | Build and smoke-test the minified release app.                                          |
| B-14      | Android libraries lack consumer ProGuard rules.                                                                                 | Provide `consumer-rules.pro` for Android library modules.                               |
| B-15      | Remote DTO fields are not validated.                                                                                            | Reject invalid IDs and blank required fields in `TrackRemoteMapper`.                    |
| B-16      | Removed catalog records remain in the local cache.                                                                              | Reconcile authoritative catalog results, including clearing all rows on an empty result. |
| B-17      | Catalog records are modeled as albums rather than tracks.                                                                       | Model each catalog row as `Track`; retain `albumId` as its album grouping identifier.   |

---

### 1.6 Additional SOURCE technical debt

| Debt | Decision |
|---|---|
| Retrofit / OkHttp stack | Rewrite with Ktor. |
| `AlbumDto` used directly in UI | Rewrite: DTO must not cross Infrastructure boundary. |
| `DetailsActivity` placeholder image | Drop. |
| Spark dependency | Drop unless a deliberate visual design decision later requires it; use Material 3 baseline. |
| `AnalyticsHelper` and persisted fake analytics | Drop and replace with optional no-op `AnalyticsPort` only if event tracking is retained. |
| `PhotoApp` manual dependency container | Rewrite as `AlbumsApp` that starts Koin. |
| Template Android test and template unit test | Drop/replace with meaningful tests. |
| Hard-coded UI dimensions and no accessibility semantics | Rewrite in presentation components. |
| Direct network list with no cache reconciliation | Rewrite around Room source of truth. |
| No timestamp for refresh freshness | Add `CatalogMetadataEntity` persisted in Room. |
| No loading/error/freshness model | Rewrite with screen `StateFlow` state. |
| No release validation evidence | Add explicit release build/smoke checklist. |

---

### 1.7 TARGET current state

**TARGET:** `/home/kaltoros/Desktop/Wevioo technical assesment/migrated`

Current state:

- One module: `:app`.
- Basic Compose template only.
- Root package: `fr.leboncoin.androidrecruitmenttestapp`.
- `minSdk = 24`, `compileSdk = 37`, `targetSdk = 37`.
- Graphify exists at `../graphify-out`.
- Graphify hook was installed previously.
- Existing graph represents only the starter template.
- An untracked `Agent.md` exists with only Graphify guidance. The canonical file is `../AGENTS.md` (matching REFERENCE); chunk C-01 replaces the ambiguous `Agent.md` with it.
- Existing unrelated working-tree changes must be preserved and reviewed before migration work begins:
  - `../settings.gradle.kts`
  - `.idea/*`
  - Graphify cache/build-state files

No implementation chunk may accidentally commit IDE files or unrelated local changes.

---

## 2. Target architecture

### 2.1 Android SDK decision

| Setting | Proposed value | Justification |
|---|---:|---|
| `minSdk` | 24 | Non-negotiable assignment requirement. |
| `compileSdk` | 37 | TARGET template and REFERENCE version catalog use 37; standardize this setting across Android modules. |
| `targetSdk` | 37 | Align target behavior with compiled platform and REFERENCE. Validate installed SDK and AGP/Kotlin compatibility in Chunk 2. |
| Java/Kotlin target | Java 17 / Kotlin JVM 17 | Modern Android/AGP-compatible baseline; verify against the chosen AGP version during Chunk 2. |

If the installed stable Android SDK does not contain API 37, execution must stop and report that environment mismatch rather than silently downgrade only one module.

---

### 2.2 Module layout

```text
:app

:domain:albums:model
:domain:albums:core

:application:albums

:infrastructure:http-client
:infrastructure:albums:album-remote-datasource
:infrastructure:albums:album-local-datasource
:infrastructure:albums:album-data

:presentation:ui-kit
:presentation:albums:presenter
:presentation:albums:ui
```

This mirrors REFERENCE's layer-first / feature-second organization without introducing unnecessary modules.

| Module | Responsibility |
|---|---|
| `:app` | Android application, Koin startup, MainActivity, Nav3 host, manifest, build variants. |
| `:domain:albums:model` | Immutable `Track`, identifiers, domain errors/outcomes. |
| `:domain:albums:core` | Repository ports and domain services. |
| `:application:albums` | Use cases: observe all/favorite tracks, refresh, observe detail, toggle favorite. |
| `:infrastructure:http-client` | Ktor HTTP client and configuration. |
| `:infrastructure:albums:album-remote-datasource` | Catalog DTO, mapper, and remote data source. |
| `:infrastructure:albums:album-local-datasource` | Room database, entities, DAOs, paging source, and local data source. |
| `:infrastructure:albums:album-data` | Repository adapter orchestrating catalog refresh and local source of truth. |
| `:presentation:ui-kit` | Shared Material 3 theme, reusable loading/error/empty states, adaptive navigation helpers. |
| `:presentation:albums:presenter` | ViewModels, stateful `Screen` composables that collect ViewModels, domain-to-UI mappers, presenter DI. |
| `:presentation:albums:ui` | Stateless `Content` composables, immutable UI state/item models, stable event-handler contracts, views/widgets/components and previews. |

### 2.3 Dependency direction

```text
app
 ├── presentation:albums:ui
 ├── presentation:albums:presenter
 ├── presentation:ui-kit
 ├── application:albums
 ├── infrastructure:http-client
 ├── infrastructure:albums:album-data
 ├── infrastructure:albums:album-local-datasource
 └── infrastructure:albums:album-remote-datasource

presentation:albums:ui
 └── presentation:ui-kit

presentation:albums:presenter
 ├── presentation:albums:ui
 ├── application:albums
 └── domain:albums:model

application:albums
 └── domain:albums:core

infrastructure:albums:album-data
 ├── domain:albums:core
 └── domain:albums:model

infrastructure:albums:album-local-datasource
 ├── infrastructure:albums:album-data
 └── domain:albums:model

infrastructure:albums:album-remote-datasource
 ├── infrastructure:albums:album-data
 └── domain:albums:model

domain:albums:core
 └── domain:albums:model
```

Rules:

- Domain never imports Android, Room, Ktor, Compose, Navigation, or Koin Android APIs.
- Presentation never imports DTOs, entities, DAOs, or Ktor classes.
- Infrastructure implements domain ports; it never dictates domain models.
- `:app` is the composition root and is the only module allowed to know all concrete implementations.
- `:presentation:albums:presenter` depends on `:presentation:albums:ui`; the UI module must never depend on presenter.
- All Navigation 3 entry providers, back-stack construction, and adaptive list-detail scene wiring live in `:app`.
- Dependency graph must remain acyclic.

### 2.4 Package convention

Root package remains:

```text
fr.leboncoin.androidrecruitmenttestapp
```

Examples:

```text
fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.TrackRepositoryPort
fr.leboncoin.androidrecruitmenttestapp.application.albums.RefreshTracksUseCase
fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.TrackRemoteDataSource
fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.AlbumsDatabase
fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list.TrackListViewModel
fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.TrackDetailContent
```

This adapts REFERENCE's `domain`, `application`, `infrastructure`, `presenter`, and `ui` package vocabulary.
The Gradle module and package paths retain `albums` as the feature boundary; catalog item types use
`Track` because each remote record is a track, and `albumId` identifies its album grouping.

### 2.5 Libraries

Versions are initially based on the REFERENCE version catalog and must be reconciled with TARGET's AGP/Kotlin compatibility in Chunk 2.

| Concern | Chosen library |
|---|---|
| DI | Koin BOM, Koin annotations, Koin compiler plugin, Koin Compose ViewModel / Navigation 3 integration. |
| Networking | Ktor client with Android/OkHttp engine, ContentNegotiation, kotlinx.serialization, debug-only Logging plugin. |
| Persistence | Room 2.8.x, KSP, Room Paging. |
| Paging | `androidx.paging:paging-runtime`, `paging-compose`. |
| UI | Jetpack Compose Material 3 and adaptive Material 3. |
| Navigation | `navigation3-runtime`, `navigation3-ui`, `lifecycle-viewmodel-navigation3`, adaptive Navigation 3 support. |
| Images | Coil 3 Compose with the Coil Ktor network fetcher; image requests share the Ktor HTTP stack and use no custom User-Agent. |
| Tests | JUnit 5 for JVM tests, JUnit 4 for instrumentation, `kotlinx-coroutines-test`, Turbine, Room testing with `BundledSQLiteDriver`, Paging testing, and app-level AndroidX Compose/UI tests. |
| Coverage | Kover JVM/module coverage report; coverage complements, but does not replace, behavior-focused tests. |
| Serialization | Kotlinx Serialization. |

### 2.6 Offline-first source of truth

**Room is the sole UI source of truth.**

Network flow:

```text
Ktor catalog request
  -> DTO validation/mapping
  -> Room transaction:
       upsert current catalog fields
       preserve locally-owned isFavorite
       delete rows absent from successful full-catalog response
       update successfulRefreshEpochMillis
  -> Room invalidates PagingSource
  -> Flow<PagingData<Track>> updates UI
```

Database:

```text
albums
- album_id: Long primary key
- album_grouping_id: Long
- title: String
- image_url: String
- thumbnail_url: String
- is_favorite: Boolean
- refreshed_at_epoch_millis: Long

catalog_metadata
- singleton_id: Int primary key
- last_successful_refresh_epoch_millis: Long

album_list_preferences
- singleton_id: Int primary key
- selected_filter: String // ALL or FAVORITES
```

Favorites are local user-owned data for records that remain in the catalog. Reconciliation preserves
`is_favorite` for IDs present in the latest successful full response. The remote catalog is
authoritative: if an album disappears, delete its local row even when it was favorite. A failed or
invalid refresh never triggers deletion. A successful empty catalog response clears every local row,
including favorites. The All/Favorites filter selection is persisted in Room and restored after
process recreation.

### 2.7 Paging strategy

Use a **Room DAO `PagingSource<Int, TrackEntity>`**, wrapped by `Pager`, mapped to `Flow<PagingData<Track>>`.

Do **not** use `RemoteMediator` because:

- The endpoint returns a finite non-paged JSON catalog.
- There is no server page key, offset, cursor, or continuation model.
- A mediator would add remote-key complexity without a true paginated remote source.
- Offline-first behavior is best served by a separate refresh use case that persists the whole catalog transactionally.

The list ViewModel owns a separate refresh state:

```kotlin
data class TrackListUiState(
    val tracks: Flow<PagingData<TrackListItemUi>>,
    val refresh: RefreshUiState,
    val lastUpdated: Instant?,
)
```

The paging flow remains a property inside `TrackListUiState`; the presenter-owned stateful Screen collects the ViewModel state and passes it to stateless UI Content. Initial refresh starts once in `init`, never in a recomposing screen effect.

### 2.8 Source-to-target mapping

| SOURCE component | TARGET location/layer | Action |
|---|---|---|
| `AlbumDto` | `infrastructure:albums:album-remote-datasource/.../TrackResponseDto.kt` | Rewrite as network-only DTO. |
| `AlbumRepository` | `domain:albums:core/TrackRepositoryPort.kt` and `infrastructure:albums:album-data/TrackRepositoryAdapter.kt` | Rewrite. |
| `AlbumApiService` | `infrastructure:albums:album-remote-datasource/TrackRemoteDataSourceImpl.kt` | Rewrite with Ktor. |
| `DataDependencies` | Koin modules in all layers | Drop. |
| `AppDependenciesProvider` | Koin compiler-generated graph | Drop. |
| `PhotoApp` | `AlbumsApp` | Rewrite; starts Koin. |
| `AlbumsViewModel` | `TrackListViewModel` | Rewrite. |
| `AlbumsScreen` | `TrackListScreen` | Rewrite for paging/load states/favorites/adaptive layout. |
| `AlbumItem` | `TrackListRow` | Rewrite; correct vocabulary and modifier behavior. |
| `DetailsActivity` | `TrackDetailScreen` + `TrackDetailViewModel` | Drop Activity; rewrite as Nav3 destination. |
| `AnalyticsHelper` | optional `AnalyticsPort` + no-op adapter | Drop legacy implementation; add only if needed. |
| Retrofit/OkHttp logging | Ktor client module | Rewrite. |
| Spark | Material 3 ui-kit | Drop. |

---

## 3. Chunk list

> Every chunk after C-01 must read `/home/kaltoros/Desktop/Wevioo technical assesment/migrated/AGENTS.md` first.
> Every code chunk must run `graphify update .` after successful implementation and before its commit.

---

### C-00 — Graphify SOURCE baseline

**Objective**
Install Graphify integration in SOURCE and generate its first persistent code graph so later migration chunks use graph evidence rather than broad raw-file searches.

**Depends on**
None.

**Inputs to read**
- `~/Desktop/TaskMaster-KMP/AGENTS.md`
- `~/Desktop/TaskMaster-KMP/graphify-out/GRAPH_REPORT.md`
- `/home/kaltoros/Desktop/Wevioo technical assesment/android-technical-test/README.md`
- `/home/kaltoros/Desktop/Wevioo technical assesment/android-technical-test/BUGS.md`

**Files to create/modify**
Within SOURCE only:
- `graphify-out/**`
- `.gitattributes`
- Git hooks under `.git/hooks/**`
- `../AGENTS.md` only if `graphify agents install` creates it.

**Step-by-step instructions**
1. Verify SOURCE is the intended Git worktree and record `git status --short`; do not clean its existing changes.
2. Confirm the Graphify CLI exists: `command -v graphify`.
3. In SOURCE, execute:
   ```bash
   graphify . --code-only
   graphify cluster-only .
   graphify hook install
   graphify agents install
   graphify hook status
   ```
4. Verify:
   - `../graphify-out/graph.json`
   - `../graphify-out/graph.html`
   - `../graphify-out/GRAPH_REPORT.md`
   - `.gitattributes` merge-driver entry
   - installed hook status.
5. Query the SOURCE graph before later source inspection:
   ```bash
   graphify query "Describe album network flow, dependency wiring, screens, tests, and persistence."
   graphify query "Find GlobalScope, SharedFlow, Retrofit, DetailsActivity, AnalyticsHelper, and AlbumItem."
   ```

**Out of scope**
Do not repair SOURCE code, overwrite SOURCE's dirty files, build SOURCE, or commit SOURCE changes unless the owner explicitly requests it.

**Acceptance criteria**
- SOURCE graph output exists and Graphify status reports installed hooks.
- `GRAPH_REPORT.md` and Graphify queries identify current source components.
- Existing SOURCE modifications remain intact.

**Verification commands**
```bash
cd "/home/kaltoros/Desktop/Wevioo technical assesment/android-technical-test"
graphify hook status
test -s graphify-out/graph.json
test -s graphify-out/GRAPH_REPORT.md
```

**Requirements covered**
Migration prerequisite; supports R-04, R-10, R-11, R-12, R-13; supports all B-01–B-17 verification.

**Risks / notes**
Graphify may not classify XML and Gradle details; raw reads remain appropriate to confirm those details.

---

### C-01 — Canonical TARGET AGENTS.md

**Objective**
Install the canonical root `../AGENTS.md` early so every later agent follows the approved architecture, Graphify, testing, and migration workflow.

**Depends on**
C-00.

**Inputs to read**
- TARGET `Agent.md`
- REFERENCE `../AGENTS.md`
- The approved `../AGENTS.md` delivered alongside this plan.

**Files to create/modify**
- `/home/kaltoros/Desktop/Wevioo technical assesment/migrated/AGENTS.md`
- Remove `/home/kaltoros/Desktop/Wevioo technical assesment/migrated/Agent.md` after confirming its useful Graphify content is already covered by `../AGENTS.md`.

**Step-by-step instructions**
1. Copy the approved `../AGENTS.md` verbatim to the TARGET root.
2. Confirm the Graphify rules from the existing mixed-case file are covered; add any missing rule to `../AGENTS.md` under "Graphify usage".
3. Remove the ambiguous `Agent.md` to avoid case-sensitivity duplication.
4. Do not create nested agent files; REFERENCE has only a root instruction file.

**Out of scope**
Do not alter Gradle, app code, or Graphify outputs.

**Acceptance criteria**
- Exactly one root agent instruction file exists: `../AGENTS.md`.
- It includes architecture, DI, test, Graphify, chunk workflow, documentation precedence, and release-gate rules.

**Verification commands**
```bash
test -f AGENTS.md
test ! -f Agent.md
grep -n "Graphify\|Koin\|Room\|Navigation 3\|Definition of done" AGENTS.md
```

**Requirements covered**
R-08, R-09, R-10, R-13, R-17; B-01–B-17.

**Risks / notes**
This file becomes binding guidance for all later chunks.

---

### C-02 — Gradle foundation and version catalog

**Objective**
Establish a compatible Android/Kotlin/Koin/Ktor/Room/Paging/Nav3 dependency catalog and standard SDK policy.

**Depends on**
C-01.

**Inputs to read**
- TARGET `../AGENTS.md`
- TARGET `../gradle/libs.versions.toml`
- TARGET `../build.gradle.kts`, `settings.gradle.kts`, `app/build.gradle.kts`
- REFERENCE `../gradle/libs.versions.toml`
- REFERENCE module build files for plugin application patterns.

**Files to create/modify**
- `../gradle/libs.versions.toml`
- `../build.gradle.kts`
- `../settings.gradle.kts`
- `../gradle.properties`
- `../app/build.gradle.kts`

**Step-by-step instructions**
1. Retain `compileSdk = 37`, `targetSdk = 37`, `minSdk = 24` centrally.
2. Add catalog aliases for:
   - Android application/library, Kotlin Android, Compose, KSP, Kotlin serialization.
   - Koin BOM, annotations, compiler plugin, Compose/ViewModel/Nav3 integrations.
   - Ktor Android/OkHttp engine, serialization, logging.
   - Room runtime/compiler/paging/testing.
   - Paging runtime/compose/testing.
   - Navigation 3 runtime/UI/ViewModel/adaptive.
   - Coil Compose/Ktor network.
   - coroutines-test and Turbine.
3. Apply plugin aliases as `apply false` at root.
4. Standardize Java/Kotlin target at 17.
5. Make app release minification enabled but defer specific keep rules to C-16.
6. Remove template-only dependencies that will not be used after module split.

**Out of scope**
Do not create feature modules or production classes yet.

**Acceptance criteria**
- Version catalog contains all required aliases.
- Root/app Gradle syntax is valid.
- SDK values are consistent.

**Verification commands**
```bash
./gradlew :app:tasks --all
./gradlew :app:assembleDebug
```

**Requirements covered**
R-01, R-07, R-13; B-13, B-14.

**Risks / notes**
If a REFERENCE version cannot resolve against TARGET's AGP/Kotlin combination, pin the nearest compatible stable version and document the divergence in `ARCHITECTURE.md`.

---

### C-03 — Multi-module skeleton and dependency boundaries

**Objective**
Create the approved modules and enforce an acyclic hexagonal dependency graph while keeping the app buildable.

**Depends on**
C-02.

**Inputs to read**
- TARGET `../AGENTS.md`
- REFERENCE `../settings.gradle.kts`
- REFERENCE layer module `../build.gradle.kts` files.
- Graphify query in REFERENCE: `"What modules depend on TaskRepositoryPort and TaskRepositoryAdapter?"`

**Files to create/modify**
- `../settings.gradle.kts`
- Module build files for all modules listed in Section 2.2.
- `consumer-rules.pro` in every Android library module.
- `proguard-rules.pro` where the Android module build declares one.
- Minimal module manifests for Android library modules requiring them.

**Step-by-step instructions**
1. Include all ten modules in `../settings.gradle.kts`.
2. Create empty source roots and build files.
3. Configure module dependencies exactly per Section 2.3.
4. Add only required Android plugins to Android modules; pure Kotlin modules remain non-Android where feasible.
5. Ensure every declared consumer ProGuard file exists.
6. Preserve `:app` as the only Android application module.
7. Add a short dependency graph comment to `../settings.gradle.kts`.

**Out of scope**
Do not implement networking, Room, UI, or business behavior.

**Acceptance criteria**
- All modules resolve.
- No module depends upward on a presentation or app module.
- Every configured rules file exists.

**Verification commands**
```bash
./gradlew projects
./gradlew assembleDebug
./gradlew :app:dependencies
```

**Requirements covered**
R-10, R-12, R-13; B-09, B-13, B-14.

**Risks / notes**
This is the only intentionally broad Gradle chunk; it is foundational and must remain mechanical.

---

### C-04 — Koin composition root and DI skeleton

**Objective**
Replace manual dependency wiring with generated Koin modules and a single Android composition root.

**Depends on**
C-03.

**Inputs to read**
- TARGET `../AGENTS.md`
- REFERENCE Koin module files listed in Section 1.1.
- REFERENCE Graphify nodes `TaskMasterApplication`, `TasksDomainModule`, `TaskDataModule`, `LocalDataSourceModule`.

**Files to create/modify**
- `app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/AlbumsApp.kt`
- `app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/di/AppModule.kt`
- Layer module marker files:
  - `domain/albums/core/.../AlbumsDomainModule.kt`
  - `application/albums/.../TracksUseCaseModule.kt`
  - `infrastructure/http-client/.../HttpClientModule.kt`
  - `infrastructure/albums/album-local-datasource/.../AlbumsLocalModule.kt`
  - `infrastructure/albums/album-data/.../AlbumsDataModule.kt`
  - `presentation/albums/presenter/.../AlbumsPresenterModule.kt`
- `../app/src/main/AndroidManifest.xml`

**Step-by-step instructions**
1. Add `@Module` / `@ComponentScan` marker modules in each relevant layer.
2. Start Koin exactly once from `AlbumsApp.onCreate`.
3. Register generated module sets and explicit Android providers.
4. Replace manifest application class with `AlbumsApp`.
5. Delete legacy `PhotoApp.kt` and `di/AppDependenciesProvider.kt` if present in TARGET.
6. Do not use `ViewModelProvider.Factory`, unchecked casts, static providers, or global loggers.

**Out of scope**
Do not implement real Ktor, Room, use cases, or screens.

**Acceptance criteria**
- Application starts Koin once.
- Legacy manual DI files are absent.
- Koin compile generation succeeds.

**Verification commands**
```bash
./gradlew :app:assembleDebug
./gradlew :app:kspDebugKotlin
```

**Requirements covered**
R-10, R-13; B-09.

**Risks / notes**
Use Koin's compiler diagnostics as a release blocker; do not bypass failed dependency resolution with service locators.

---

### C-05 — Domain album model, ports, and domain tests

**Objective**
Create framework-independent track vocabulary, repository ports, errors, and domain test infrastructure.

**Depends on**
C-04.

**Inputs to read**
- TARGET `../AGENTS.md`
- REFERENCE `TaskRepositoryPort.kt`
- REFERENCE Graphify nodes `ResourceState`, `Task`, `TaskRepositoryPort`.

**Files to create/modify**
- `domain/albums/model/src/main/.../Track.kt`
- `domain/albums/model/src/main/.../TrackId.kt` if value classes are chosen
- `domain/albums/core/src/main/.../TrackRepositoryPort.kt`
- `domain/albums/core/src/main/.../CatalogRefreshResult.kt`
- `domain/albums/core/src/main/.../TrackLookupResult.kt`
- Domain tests under corresponding `src/test`.

**Step-by-step instructions**
1. Define immutable domain `Track` with:
   ```kotlin
   val id: Long
   val albumId: Long
   val title: String
   val imageUrl: String
   val thumbnailUrl: String
   val isFavorite: Boolean
   ```
2. Use "Album ID" for `id` and "Album Grouping ID" for `albumId`.
3. Define `TrackRepositoryPort`:
   ```kotlin
   fun observeTracks(): Flow<PagingData<Track>>
   fun observeTrack(trackId: Long): Flow<Track?>
   suspend fun refreshCatalog(): CatalogRefreshResult
   suspend fun setFavorite(trackId: Long, isFavorite: Boolean): Result<Unit>
   ```
4. Define explicit failures/results; no nullable exception-swallowing control flow.
5. Add pure domain tests for identities/results and invalid input behavior.

**Out of scope**
No Room, Ktor, ViewModels, or Compose.

**Acceptance criteria**
- No Android imports in domain.
- Domain names use `Track` for catalog records; `albumId` remains the album grouping ID.
- Unit tests cover domain results and identity semantics.

**Verification commands**
```bash
./gradlew :domain:albums:model:test :domain:albums:core:test
```

**Requirements covered**
R-04, R-05, R-10, R-13, R-14; B-07, B-12, B-15, B-17.

**Risks / notes**
Keep `PagingData` exposure because it is a stated architecture constraint and matches REFERENCE.

---

### C-06 — Ktor catalog client and mapper tests

**Objective**
Implement the track catalog network adapter with the required endpoint, validation, and debug-only Ktor logging.

**Depends on**
C-05.

**Inputs to read**
- TARGET `../AGENTS.md`
- SOURCE Graphify query: `"AlbumApiService endpoint and AlbumDto data fields"`
- SOURCE `data/.../AlbumApiService.kt`
- REFERENCE version catalog Ktor/Kotlin serialization conventions.

**Files to create/modify**
- `infrastructure/albums/album-remote-datasource/.../TrackResponseDto.kt`
- `infrastructure/albums/album-remote-datasource/.../TrackRemoteDataSourceImpl.kt`
- `infrastructure/http-client/.../HttpClientProvider.kt`
- `infrastructure/albums/album-remote-datasource/.../TrackRemoteMapper.kt`
- Tests under `infrastructure/albums/album-remote-datasource/src/test`.

**Step-by-step instructions**
1. Set base URL to:
   ```text
   https://leboncoin.github.io/
   ```
2. Request:
   ```text
   android-technical-test/technical-test.json
   ```
3. Configure Ktor:
   - JSON `ignoreUnknownKeys = true`.
   - explicit timeouts.
   - response validation / mapped failure.
   - Logging plugin only in debug configuration.
4. Do not add a custom User-Agent to album or Coil image requests.
5. Validate/mapping failures return explicit error results.
6. Test valid DTO mapping, malformed/blank required values, HTTP failures, and endpoint path.

**Out of scope**
No repository orchestration, Room, UI, or image composables.

**Acceptance criteria**
- No Retrofit/OkHttp interceptor classes remain in TARGET production code.
- Debug logging is conditionally configured correctly.
- Mapper tests pass.

**Verification commands**
```bash
./gradlew :infrastructure:albums:album-remote-datasource:test
```

**Requirements covered**
R-04, R-07, R-13; B-01, B-08, B-11, B-15, B-17.

**Risks / notes**
Ktor's Android engine may use OkHttp internally; that is acceptable. Retrofit is prohibited.

---

### C-07 — Room local source of truth and persistence tests

**Objective**
Create Room storage for tracks, favorites, freshness metadata, and Room-backed paging.

**Depends on**
C-05.

**Inputs to read**
- TARGET `../AGENTS.md`
- REFERENCE `LocalDataSourceModule.kt`, `TaskDao.kt`
- REFERENCE Graphify nodes `TasksDatabase`, `TagEntity`, `StableLazyPagingItems`.

**Files to create/modify**
- `infrastructure/albums/album-local-datasource/.../AlbumsDatabase.kt`
- `.../TrackEntity.kt`
- `.../CatalogMetadataEntity.kt`
- `.../TrackDao.kt`
- `.../CatalogMetadataDao.kt`
- `.../CatalogMetadataEntity.kt` (persisted All/Favorites filter)
- `.../CatalogMetadataDao.kt`
- `.../TrackLocalDataSource.kt`
- `.../TrackLocalMapper.kt`
- `.../AlbumsLocalModule.kt`
- Room tests.

**Step-by-step instructions**
1. Create `albums` and `catalog_metadata` tables per Section 2.6.
2. Implement:
   ```kotlin
   fun observePagedTracks(): Flow<PagingData<Track>>
   fun observePagedFavoriteTracks(): Flow<PagingData<Track>>
   fun observeTrack(trackId: Long): Flow<Track?>
   suspend fun setFavorite(id: Long, isFavorite: Boolean)
   suspend fun replaceCatalogPreservingFavorites(tracks: List<Track>)
   suspend fun lastSuccessfulRefresh(): Instant?
   ```
3. Use Room `@Transaction` for reconciliation.
4. Make DAO ordering deterministic, e.g. grouping ID then Album ID.
5. Verify favorite persistence across database recreation.
6. Add tests for upsert, delete absent records, favorite preservation, detail lookup, and paging ordering.

**Out of scope**
No remote refresh call, ViewModel, navigation, or Compose UI.

**Acceptance criteria**
- Room remains the only observable data source.
- `PagingSource` comes from Room DAO.
- Favorite state survives database reopen for retained catalog rows.
- Missing catalog rows are deleted regardless of favorite status.
- All/Favorites selection survives database reopen.
- DAO/local source tests run on the JVM using `BundledSQLiteDriver`.

**Verification commands**
```bash
./gradlew :infrastructure:albums:album-local-datasource:test
```

**Requirements covered**
R-02, R-05, R-10, R-13, R-14; B-03, B-06, B-14, B-16.

**Risks / notes**
Do not store favorites separately unless a future schema needs it; a boolean is sufficient and simplifies transactional reconciliation.

---

### C-08 — Repository refresh reconciliation and offline tests

**Objective**
Implement the Infrastructure repository adapter that refreshes the catalog into Room while the UI always reads Room.

**Depends on**
C-06, C-07.

**Inputs to read**
- TARGET `../AGENTS.md`
- REFERENCE `TaskRepositoryAdapter.kt`
- REFERENCE Graphify nodes `TaskRepositoryAdapter`, `TaskRepositoryPort`.
- C-07 Room tests.

**Files to create/modify**
- `infrastructure/albums/album-data/.../TrackRepositoryAdapter.kt`
- `infrastructure/albums/album-data/.../AlbumsDataModule.kt`
- `infrastructure/albums/album-data/src/test/.../TrackRepositoryAdapterTest.kt`
- Fakes in the same test source set.

**Step-by-step instructions**
1. Bind adapter to `TrackRepositoryPort` with:
   ```kotlin
   @Single(binds = [TrackRepositoryPort::class])
   ```
2. Delegate observes to local data source.
3. On `refreshCatalog()`:
   - fetch network records,
   - map and validate,
   - transactionally reconcile local catalog,
   - write successful refresh timestamp,
   - return success.
4. On refresh failure:
   - preserve cached rows,
   - return a typed failure containing whether cache is available.
5. Test:
   - successful initial refresh;
   - stale cache + remote failure;
   - empty cache + remote failure;
   - favorite preservation;
   - removal of stale remote rows;
   - mapping failure does not corrupt cache.

**Out of scope**
No use cases or UI.

**Acceptance criteria**
- Network failures never erase cached tracks.
- Repository tests prove favorites remain for retained IDs and absent IDs are deleted even when
  favorite.
- Failed/invalid refreshes preserve the complete cached catalog.
- No swallowed exception path exists.

**Verification commands**
```bash
./gradlew :infrastructure:albums:album-data:test
```

**Requirements covered**
R-02, R-04, R-05, R-13, R-14; B-01, B-07, B-16.

**Risks / notes**
The stale indicator belongs to presentation, but stale/cache availability facts must be exposed by repository outcomes.

---

### C-09 — Application use cases and fake-based tests

**Objective**
Add application-layer orchestration with narrow use cases and deterministic fake-based tests.

**Depends on**
C-05, C-08.

**Inputs to read**
- TARGET `../AGENTS.md`
- REFERENCE `TasksUseCaseModule.kt`
- REFERENCE Graphify nodes `ListAvailableTagsUseCase`, `GetTaskByIdUseCase`.

**Files to create/modify**

- `application/albums/.../ObserveTracksUseCase.kt`
- `application/albums/.../ObserveFavoriteTracksUseCase.kt`
- `application/albums/.../RefreshTracksUseCase.kt`
- `application/albums/.../ObserveTrackUseCase.kt`
- `application/albums/.../SetTrackFavoriteUseCase.kt`
- `application/albums/.../TracksUseCaseModule.kt`
- Unit tests plus `FakeTrackRepository`.

**Step-by-step instructions**
1. Keep use cases single-purpose and constructor-injected.
2. Pass `Flow<PagingData<Track>>` through `ObserveTracksUseCase`; use `ObserveFavoriteTracksUseCase`
   for favorite tracks.
3. Emit analytics events from application use cases rather than directly from UI or infrastructure.
4. Add validation for invalid Album IDs in detail/favorite use cases.
5. Use fakes rather than mocks.
6. Test delegation, invalid IDs, refresh success/failure, favorite propagation, and analytics event forwarding.

**Out of scope**
No Android `ViewModel` or Compose code.

**Acceptance criteria**
- Application module has no Room/Ktor/Compose imports.
- Tests use `runTest`.
- Fakes expose controllable flows/results.

**Verification commands**
```bash
./gradlew :application:albums:test
```

**Requirements covered**
R-04, R-05, R-06, R-10, R-13, R-14; B-06, B-07, B-09, B-15.

**Risks / notes**
Avoid "god use cases"; application orchestration must remain readable and testable.

---

### C-10 — List presenter, state model, and lifecycle tests

**Objective**
Implement the track-list ViewModel and presenter-owned stateful Screen composable, with paging, persisted filter state, refresh/retry, explicit stale/error states, and tests.

**Depends on**
C-09.

**Inputs to read**
- TARGET `../AGENTS.md`
- SOURCE `AlbumsViewModel.kt`, `AlbumsScreen.kt`
- REFERENCE Graphify nodes `AvailableTasksViewModel`, `ResourceState`, `StableLazyPagingItems`.
- REFERENCE `TaskRepositoryPort.kt`.

**Files to create/modify**
- `presentation/albums/presenter/.../list/TrackListViewModel.kt`
- `presentation/albums/presenter/.../list/TrackListScreen.kt`
- `presentation/albums/presenter/.../list/TrackListPresenterMapper.kt`
- `presentation/albums/ui/.../view/list/TrackListUiState.kt`
- `presentation/albums/ui/.../view/list/TrackListEventHandler.kt`
- `presentation/albums/ui/.../view/list/TrackListItemUi.kt`
- `.../AlbumsPresenterModule.kt`
- Tests and `FakeTrackRepository`.

**Step-by-step instructions**
1. Expose exactly one public `StateFlow<TrackListUiState>` from the ViewModel.
2. Start initial refresh once in `init` using `viewModelScope`.
3. Expose paging flow cached with `cachedIn(viewModelScope)` and keep it inside `TrackListUiState`.
4. Keep `TrackListUiState`, item UI models, and stable UI event/action contracts in `:presentation:albums:ui`; presenter maps domain/application data into these UI-owned models.
5. Include the persisted All/Favorites selection in the UI state and observe/update it through the application/domain boundary backed by Room.
6. Represent initial loading, refreshing, content, empty, recoverable error with retry, and stale cached content with a visible stale indicator.
7. Add ViewModel actions for retry, favorite toggle, track selection, and filter selection.
8. Implement the stateful `TrackListScreen` in the presenter module. It collects the ViewModel state and delegates rendering to stateless `TrackListContent` in the UI module.
9. Do not use `GlobalScope`, replay-less `SharedFlow`, or Compose-triggered initial loads.
10. Test with JUnit 5, `runTest`, and Turbine: initial refresh once; retry; empty vs error; stale cache; favorite success/failure; filter restoration/update; and no duplicate refresh after collector recreation.

**Out of scope**
No stateless list Content implementation or Navigation 3 host; those are handled in C-12 and C-13.

**Acceptance criteria**
- State survives collector recreation.
- Paging flow is part of `TrackListUiState`.
- Filter selection is sourced from Room and survives process recreation.
- No duplicate initial load is caused by recomposition.
- Every error is represented to UI.

**Verification commands**
```bash
./gradlew :presentation:albums:presenter:test
```

**Requirements covered**
R-04, R-05, R-13, R-14, R-16; B-02, B-03, B-04, B-07.

**Risks / notes**
A paging `LoadState` handles page-level rendering; ViewModel refresh state handles catalog sync and stale messaging.

---

### C-11 — Detail presenter and cache-backed detail tests

**Objective**
Implement typed Track-ID detail lookup from local storage only, with favorite actions and NotFound state.

**Depends on**
C-09, C-10.

**Inputs to read**
- TARGET `../AGENTS.md`
- SOURCE `DetailsActivity.kt`, `MainActivity.kt`
- REFERENCE Graphify nodes `GetTaskByIdUseCase`, `TaskDetailsViewModel`, `DetailView`.

**Files to create/modify**
- `presentation/albums/presenter/.../detail/TrackDetailViewModel.kt`
- `presentation/albums/presenter/.../detail/TrackDetailScreen.kt`
- `presentation/albums/presenter/.../detail/TrackDetailPresenterMapper.kt`
- `presentation/albums/ui/.../view/detail/TrackDetailUiState.kt`
- `presentation/albums/ui/.../view/detail/TrackDetailEventHandler.kt`
- Detail presenter tests.

**Step-by-step instructions**
1. Keep Navigation 3 destination keys and entry providers in `:app`; the presenter must not own navigation wiring.
2. The app's detail entry provider resolves `TrackDetailViewModel` through Koin and passes the key's `trackId` using `parametersOf(key.trackId)`.
3. Observe `ObserveTrackUseCase(trackId)` only; do not call catalog refresh.
4. Keep `TrackDetailUiState` and its stable event-handler contract in `:presentation:albums:ui`; presenter maps domain data into that model.
5. Render explicit Loading, Content, NotFound, and Error states through the presenter-owned stateful `TrackDetailScreen`.
6. Favorite toggles use the same application use case as list so Room invalidation updates both screens.
7. Test valid ID content, missing ID NotFound, favorite synchronization, favorite failure, and absence of any network dependency.

**Out of scope**
No stateless detail Content implementation or Navigation 3 host.

**Acceptance criteria**
- Detail navigation always receives Track ID.
- The app entry provider passes the key's Track ID through Koin `parametersOf`.
- Missing records never produce a blank screen.
- No `DetailsActivity` exists in TARGET.

**Verification commands**
```bash
./gradlew :presentation:albums:presenter:test
```

**Requirements covered**
R-05, R-06, R-14, R-16; B-02, B-05, B-06, B-07.

**Risks / notes**
Use one `MainActivity`; destination keys replace string routes and Intent extras.

---

### C-12 — UI kit and stateless album list/detail content

**Objective**
Create the stateless UI library and reusable composable hierarchy, with accessible list/detail content and previews.

**Depends on**
C-10, C-11.

**Inputs to read**
- TARGET `../AGENTS.md`
- SOURCE `AlbumItem.kt`, `AlbumsScreen.kt`
- REFERENCE Graphify nodes `StableLazyPagingItems`, `TaskListComponents`, `TaskCardItemView`.
- REFERENCE `../presentation/ui-kit` components as needed.

**Files to create/modify**
- `presentation/ui-kit/.../theme/AlbumsTheme.kt`
- `presentation/ui-kit/.../state/LoadingContent.kt`
- `presentation/ui-kit/.../state/ErrorContent.kt`
- `presentation/ui-kit/.../state/EmptyContent.kt`
- `presentation/albums/ui/.../view/list/TrackListContent.kt`
- `presentation/albums/ui/.../view/detail/TrackDetailContent.kt`
- `presentation/albums/ui/.../widget/TrackListRow.kt`
- `presentation/albums/ui/.../widget/TrackDetailHeader.kt`
- `presentation/albums/ui/.../component/TrackThumbnail.kt`
- `presentation/albums/ui/.../component/FavoriteHeart.kt`
- UI-owned immutable state/item/action/event-handler models.
- Compose previews for every public composable.

**Step-by-step instructions**
1. Keep `:presentation:albums:ui` stateless: no ViewModel collection and no application use-case calls.
2. Organize UI packages as `view`, `widget`, and `component`: views compose widgets; widgets compose components.
3. Keep public composables to at most three parameters: `modifier`, immutable `uiState`, and stable `eventHandler`. For a simple, fixed, well-defined action that is not expected to scale, one lambda (for example, a button's `onClick`) is acceptable.
4. Add at least one `@Preview` for every public composable.
5. Use simple track rows containing thumbnail, title, `Album #<albumGroupingId>`, and favorite heart.
6. Include an All / Favorites filter control, with selection supplied by persisted UI state.
7. Use stable Lazy list keys based on Track ID.
8. Render initial loading, paging append loading/error, empty, catalog refresh error/retry, stale cached banner, and favorite control.
9. Use Coil 3 with its Ktor network fetcher for images; retain normal memory/disk caching and do not add custom headers.
10. Use the external `modifier` once at each public composable root; use independent internal modifiers for child layout.
11. Detail Content follows option A: full image from `url`, title, `Album #<albumGroupingId>`, `Album ID: <id>`, and favorite action, plus loading/NotFound/error states.
12. Add accessibility semantics/content descriptions for favorite and retry controls.

**Out of scope**
No stateful Screen composables, Navigation 3 wiring, or UI-library instrumentation tests. Presenter Screens are in C-10/C-11; app instrumentation covers behavior.

**Acceptance criteria**
- Public composables have at most three parameters, except a simple single-action lambda where appropriate.
- Views/widgets/components hierarchy is followed.
- Every public composable has a preview.
- UI module has no ViewModel/application dependency and no instrumentation test suite.
- App instrumentation tests cover user-visible behavior.

**Verification commands**
```bash
./gradlew :presentation:albums:ui:compileDebugKotlin
./gradlew :app:connectedDebugAndroidTest
```

**Requirements covered**
R-04, R-05, R-06, R-13, R-14; B-10, B-11, B-12, B-17.

**Risks / notes**
Avoid passing raw domain models deep into widgets; UI-owned immutable models make the presentation boundary explicit.

---

### C-13 — Navigation 3 and Material 3 adaptive list-detail host

**Objective**
Wire one MainActivity, typed Navigation 3 destinations, and responsive single-pane/two-pane list-detail behavior entirely in the app module.

**Depends on**
C-11, C-12.

**Inputs to read**
- TARGET `../AGENTS.md`
- REFERENCE `ListDetailScene.kt`
- REFERENCE Graphify nodes `NavigationModule`, `ListDetailScene`, `Navigator`.
- SOURCE manifest and `MainActivity.kt`.

**Files to create/modify**
- `app/src/main/java/.../MainActivity.kt`
- `app/src/main/java/.../AlbumsApp.kt`
- `../app/src/main/AndroidManifest.xml`
- `app/src/main/java/.../navigation/TrackDestinations.kt`
- `app/src/main/java/.../navigation/AlbumsNavigationHost.kt`
- `app/src/main/java/.../navigation/AlbumsListDetailScene.kt` using the Material 3 adaptive Navigation 3 list-detail scene strategy
- App instrumentation/navigation tests.

**Step-by-step instructions**
1. Delete legacy starter `Greeting` UI and remove legacy detail Activity references.
2. Keep exactly one launcher activity: `MainActivity`.
3. Keep every Navigation 3 destination key, entry provider, back-stack setup, and adaptive scene wiring in `:app`.
4. Define typed destinations carrying Track ID; do not pass DTOs or full Track objects through navigation.
5. In the detail entry provider, resolve `TrackDetailViewModel` with Koin and inject `key.trackId` via `parametersOf(key.trackId)`.
6. Use the Material 3 adaptive Navigation 3 list-detail scene strategy.
7. On compact windows, navigate from list to detail and show back navigation on detail.
8. On expanded windows, keep list visible in the list pane and selected detail visible in the detail pane; suppress redundant detail back navigation.
9. Preserve selected destination through Navigation 3 state and ViewModel state, not only ephemeral composable state.
10. Detail follows option A: show the full `url` image, title, `Album #<albumGroupingId>`, `Album ID: <id>`, and favorite action, including loading/NotFound/error states.

**Out of scope**
No release/minification hardening or documentation.

**Acceptance criteria**
- Only one launcher entry exists.
- List and detail favorites stay consistent through Room observation.
- Compact and expanded layouts work with typed Track ID destination.
- All Navigation 3 keys, entry providers, and adaptive list-detail wiring exist only in `:app`.
- Rotation/window resize does not lose selection or crash.

**Verification commands**
```bash
./gradlew :app:assembleDebug
./gradlew :app:connectedDebugAndroidTest
```

**Requirements covered**
R-05, R-06, R-13, R-15, R-16; B-05, B-10, B-11, B-12, B-17.

**Risks / notes**
Test at least a compact phone and expanded/foldable or resizable emulator configuration.

---

### C-14 — Configuration-change resilience and integration tests

**Objective**
Add explicit verification for rotation, night mode, locale, window resize, and fold/unfold-equivalent adaptive transitions.

**Depends on**
C-13.

**Inputs to read**
- TARGET `../AGENTS.md`
- C-10 and C-11 ViewModel tests.
- REFERENCE `ListDetailScene.kt`.

**Files to create/modify**
- `app/src/androidTest/.../ConfigurationChangeTest.kt`
- `presentation/albums/ui/src/androidTest/.../AdaptiveNavigationTest.kt`
- Any narrowly necessary test-only helpers.

**Step-by-step instructions**
1. Add instrumentation tests that:
   - seed deterministic Room data;
   - launch compact list;
   - select an album;
   - recreate activity;
   - assert selected/detail state is restored;
   - assert no duplicate refresh invocation using fake/test DI override.
2. Test dark theme recreation.
3. Test locale change does not crash and labels are resource-backed.
4. Test expanded layout with a resizable/foldable configuration where available.
5. Verify English and French resource-backed strings; RTL support is a roadmap item, not a current acceptance criterion.
6. Ensure no `android:configChanges` shortcut is added merely to suppress recreation.

**Out of scope**
No new production feature behavior unless a test reveals an actual state-restoration defect.

**Acceptance criteria**
- Rotation retains list/detail state.
- No duplicate initial refresh.
- Dark mode, locale, resize do not crash.
- Tests produce reproducible evidence.

**Verification commands**
```bash
./gradlew :app:connectedDebugAndroidTest \
  -Pandroid.testInstrumentationRunnerArguments.class=fr.leboncoin.androidrecruitmenttestapp.ConfigurationChangeTest
```

**Requirements covered**
R-14, R-15, R-16; B-02, B-03, B-04, B-05, B-06, B-07.

**Risks / notes**
If emulator matrix cannot simulate fold state, document the exact manual fold/unfold verification in the release gate.

---

### C-15 — Performance hardening and performance evidence

**Objective**
Harden paging/image/recomposition/startup behavior and document reproducible checks.

**Depends on**
C-13.

**Inputs to read**
- TARGET `../AGENTS.md`
- REFERENCE Graphify nodes `StableLazyPagingItems`, `TaskShimmerView`.
- C-12 list implementation.

**Files to create/modify**
- `presentation/albums/presenter/.../list/TrackListScreen.kt`
- `presentation/albums/ui/.../view/list/TrackListItemUi.kt`
- `ARCHITECTURE.md` is not modified here; evidence will later be recorded in C-17.

**Step-by-step instructions**
1. Confirm list uses:
   - Room PagingSource;
   - stable keys;
   - immutable item UI state;
   - `remember` only for stable derived UI values;
   - no item-level network work outside image loader;
   - image cache-enabled Coil loader.
2. Add paging configuration appropriate for the fixed catalog, initially:
   ```kotlin
   PagingConfig(pageSize = 30, prefetchDistance = 10, enablePlaceholders = false)
   ```
3. Verify list scrolling with Compose Layout Inspector/recomposition counts.
4. Verify startup uses cached Room data before refresh completion.
5. Add a manual performance checklist to be included in final release evidence.

**Out of scope**
Do not introduce baseline-profile tooling unless the owner expands scope; do not prematurely optimize with custom caches.

**Acceptance criteria**
- No duplicate image/header requests due to recomposition.
- List remains responsive during scroll.
- Cached data renders while refresh runs.
- Performance checklist has measurable/manual evidence fields.

**Verification commands**
```bash
./gradlew :app:assembleDebug
./gradlew :presentation:albums:ui:test
```

**Requirements covered**
R-02, R-13; B-03, B-10, B-11.

**Risks / notes**
Performance claims must be supported by actual emulator/device observations in C-19.

---

### C-16 — Release shrink rules, debug logging, and no-op analytics

**Objective**
Make release packaging safe and ensure logging/analytics satisfy privacy and lifecycle constraints.

**Depends on**
C-06, C-13.

**Inputs to read**
- TARGET `../AGENTS.md`
- SOURCE `DataModule.kt`, `AnalyticsHelper.kt`
- REFERENCE module `consumer-rules.pro` organization.

**Files to create/modify**
- `app/proguard-rules.pro`
- Every Android library module's `consumer-rules.pro`
- `infrastructure/http-client/.../HttpClientProvider.kt`
- `domain/tracking/core/.../TrackingPort.kt`
- `domain/tracking/model/.../AnalyticsEvent.kt` (sealed event interface)
- `app/.../tracking/TrackingModule.kt` (select exactly one adapter based on `BuildConfig.DEBUG`)
- Release smoke checklist test/document fragment.

**Step-by-step instructions**
1. Ensure every Android library's configured consumer rules file exists.
2. Enable and validate release shrinking.
3. Keep rules minimal; only add keep rules proven necessary by release behavior.
4. Ensure Ktor HTTP logging is debug-only.
5. Delete any context-retaining analytics behavior.
6. Define a sealed domain analytics event contract covering at least screen viewed, album selected, favorite toggled on, and favorite toggled off.
7. Application use cases emit events through `AnalyticsPort`; UI and infrastructure must not bypass the application boundary.
8. Provide a no-op adapter and a DEBUG adapter that logs events at DEBUG level only.
9. In `:app`, use a `BuildConfig.DEBUG` check to include exactly one binding: debug logging in debug builds, no-op in release. Avoid duplicate bindings/overrides.
10. Neither adapter may retain Activity/Context or persist fake analytics.
11. Build and install/run minified release on emulator/device.

**Out of scope**
No production analytics SDK integration.

**Acceptance criteria**
- `assembleRelease` succeeds.
- Shrunk release starts and loads cached/list/detail content without crash.
- No production logging interceptor/plugin in release.
- No Activity is retained by analytics.
- Debug uses the logging adapter; release uses the no-op adapter, with exactly one binding selected in `:app`.

**Verification commands**
```bash
./gradlew assembleRelease
./gradlew :app:lintRelease
```

**Requirements covered**
R-13, R-15; B-08, B-09, B-13, B-14.

**Risks / notes**
Release gate evidence (2026-12-19): `:app:assembleRelease` succeeded, and the shrunk APK launched on
Android Emulator (`sdk_gphone64_x86_64`, API 36), loaded the catalog, and retained a favorite after
force-stop and relaunch.

---

### C-17 — ARCHITECTURE.md

**Objective**
Document all architecture, pattern, library, performance, and rejected-alternative decisions required for review.

**Depends on**
C-16.

**Inputs to read**
- TARGET `../AGENTS.md`
- This plan Section 2.
- REFERENCE graph report and relevant module files.
- SOURCE README and bug ledger.

**Files to create/modify**
- `ARCHITECTURE.md`

**Step-by-step instructions**
1. Document:
   - module graph and dependency directions;
   - Hexagonal layer roles;
   - Koin compiler-plugin rationale;
   - Ktor rationale versus Retrofit;
   - Room source-of-truth rationale;
   - Room PagingSource rationale versus RemoteMediator;
   - Navigation 3 typed destinations and adaptive panes;
   - state and lifecycle model;
   - image loading/no custom User-Agent;
   - release rules/logging/privacy;
   - tests and performance strategy.
2. For each major selection, list the rejected alternative and why.
3. Explicitly map B-01 through B-17 to the final design.
4. Record SDK decisions and compatibility verification.

**Out of scope**
Do not change implementation behavior.

**Acceptance criteria**
- Document explicitly addresses R-09 and R-17.
- All major chosen and rejected alternatives are documented.
- No claim contradicts implementation.

**Verification commands**
```bash
grep -n "RemoteMediator\|Koin\|Ktor\|Room\|Navigation 3\|Rejected" ARCHITECTURE.md
```

**Requirements covered**
R-09, R-10, R-11, R-13, R-17; B-01–B-17.

**Risks / notes**
Document only verified decisions; do not claim tests or smoke results not yet executed.

---

### C-18 — TARGET bug-and-trap ledger and ROADMAP.md

**Objective**
Carry the SOURCE ledger forward with verified migration status and document realistic future evolution.

**Depends on**
C-17.

**Inputs to read**
- TARGET `../AGENTS.md`
- SOURCE `BUGS.md`
- `ARCHITECTURE.md`
- SOURCE README.

**Files to create/modify**
- `BUG_AND_TRAP_LEDGER.md`
- `ROADMAP.md`

**Step-by-step instructions**
1. In `BUG_AND_TRAP_LEDGER.md`, list B-01–B-17.
2. For each entry record:
   - SOURCE observed status;
   - TARGET correction;
   - implementation locations;
   - automated/manual verification evidence;
   - status: Planned / Implemented / Verified.
3. In `ROADMAP.md`, define sequenced future work:
   - search/filter;
   - sorting/grouping;
   - user-created collections;
   - richer offline conflict policy;
   - background refresh/WorkManager;
   - accessibility audit;
   - baseline profiles and macrobenchmarks;
   - analytics provider integration through port;
   - CI, dependency updates, and release automation.
4. Mark out-of-scope ideas distinctly from delivered requirements.

**Out of scope**
Do not implement roadmap features.

**Acceptance criteria**
- Every B-ID has a status and evidence reference.
- Roadmap satisfies R-18 without misrepresenting planned work as complete.

**Verification commands**
```bash
grep -E "B-(0[1-9]|1[0-5])" BUG_AND_TRAP_LEDGER.md
grep -n "Future\|Phase\|Out of scope" ROADMAP.md
```

**Requirements covered**
R-04, R-09, R-11, R-17, R-18; B-01–B-17.

**Risks / notes**
B-13 is Verified; see `docs/BUG_DIAGNOSIS_REPORT.md` for the release build and emulator smoke-test
evidence.

---

### C-19 — Final automated suite and release gate

**Objective**
Perform the formal acceptance gate, verify every rejection criterion, refresh Graphify, and prepare default-branch evidence.

**Depends on**
C-14, C-15, C-16, C-17, C-18.

**Inputs to read**
- TARGET `../AGENTS.md`
- `ARCHITECTURE.md`
- `BUG_AND_TRAP_LEDGER.md`
- `ROADMAP.md`
- SOURCE README.
- TARGET Graphify report.

**Files to create/modify**
- Update `BUG_AND_TRAP_LEDGER.md` only with verified evidence.
- Update `../README.md` or rename to canonical `README.md` if needed to point reviewers to architecture/roadmap/ledger and execution instructions.
- `graphify-out/**` through `graphify update .`.

**Step-by-step instructions**
1. Run all unit tests and instrumentation tests.
2. Build debug and minified release.
3. Install/run both as applicable.
4. Manually verify:
   - fresh online launch;
   - kill/restart with network disabled;
   - list/detail favorite synchronization;
   - retry and stale-cache error states;
   - rotation;
   - dark mode;
   - locale;
   - compact and expanded/resized layout;
   - release APK start and navigation.
5. Run:
   ```bash
   graphify update .
   graphify hook status
   ```
6. Verify `master` is current:
   ```bash
   git branch --show-current
   git status --short
   git log --oneline --decorate -n 20
   ```
7. Verify the default review branch is `master`; do not rename it.
8. Generate and inspect the Kover coverage report; report the measured result without treating percentage alone as proof of correctness.
9. Commit only intended files with a final conventional message, no co-author trailer.

**Out of scope**
No new architecture or feature scope. Any failing test is a blocker and must return to its owning chunk.

**Acceptance criteria**
- R-14 through R-17 all have recorded evidence.
- App does not systematically crash in debug or minified release smoke tests.
- Docs and Graphify are current.
- `master` contains every chunk commit and working tree has no unintended files.
- Kover coverage report is generated and reviewed.

**Verification commands**
```bash
./gradlew testDebugUnitTest
./gradlew connectedDebugAndroidTest
./gradlew assembleDebug assembleRelease
./gradlew :app:lintDebug :app:lintRelease
./gradlew koverHtmlReport
graphify update .
graphify hook status
git status --short
```

**Requirements covered**
R-01–R-18; B-01–B-17; all constraints.

**Risks / notes**
Never waive R-14, R-15, R-16, or R-17. A failure returns work to the relevant earlier chunk.

---

## 4. Traceability matrix

### 4.1 Assignment requirements

| Requirement | Chunks |
|---|---|
| R-01 | C-02, C-03, C-19 |
| R-02 | C-07, C-08, C-15, C-19 |
| R-03 | C-03 through C-19 |
| R-04 | C-00, C-05–C-08, C-10–C-11, C-16, C-18–C-19 |
| R-05 | C-07–C-13, C-19 |
| R-06 | C-11, C-13, C-19 |
| R-07 | C-02, C-06, C-17 |
| R-08 | C-01, every chunk commit, C-19 |
| R-09 | C-17 |
| R-10 | C-03–C-09, C-17 |
| R-11 | C-00, C-06–C-08, C-10–C-11, C-16, C-18 |
| R-12 | C-03 |
| R-13 | C-02–C-17, C-19 |
| R-14 | C-05–C-12, C-14, C-19 |
| R-15 | C-13, C-14, C-16, C-19 |
| R-16 | C-10–C-14, C-19 |
| R-17 | C-17, C-19 |
| R-18 | C-18 |

### 4.2 Bug and trap ledger

| Ledger ID | Chunks                       |
|-----------|------------------------------|
| B-01      | C-06, C-08, C-18, C-19       |
| B-02      | C-10, C-11, C-14, C-19       |
| B-03      | C-10, C-13, C-14, C-18       |
| B-04      | C-10, C-14, C-18             |
| B-05      | C-11, C-13, C-14, C-18       |
| B-06      | C-07, C-09, C-11, C-13, C-18 |
| B-07      | C-08–C-11, C-14, C-19        |
| B-08      | C-06, C-16, C-18             |
| B-09      | C-04, C-09, C-16, C-18       |
| B-10      | C-12, C-13, C-18             |
| B-11      | C-02, C-06, C-12, C-13, C-15 |
| B-12      | C-05, C-11–C-13, C-18        |
| B-13      | C-03, C-16, C-19             |
| B-14      | C-04, C-07, C-16             |
| B-15      | C-05, C-06, C-09, C-19       |
| B-16      | C-07, C-08, C-19             |
| B-17      | C-05, C-10–C-13, C-18        |

### 4.3 Constraint mapping

| Constraint | Chunks |
|---|---|
| Native Android, not KMP | C-02, C-03, C-17 |
| `minSdk = 24` | C-02, C-19 |
| Koin compiler plugin | C-02, C-04 |
| Ktor instead of Retrofit | C-02, C-06 |
| Flow of PagingData | C-05, C-07–C-10 |
| Navigation 3 / adaptive list-detail (app-owned) | C-02, C-13–C-14 |
| Hexagonal layering | C-03–C-09, C-17 |
| Multi-module | C-03 |
| Offline-first, persisted favorites and list filter | C-07–C-08, C-10–C-13 |
| Configuration changes | C-10–C-14 |
| Performance | C-12, C-15, C-19 |
| Tests (JUnit 5 JVM, JUnit 4 instrumentation, Kover) | C-02, C-05–C-12, C-14, C-19 |
| Architecture, roadmap, ledger docs | C-17, C-18 |
| Small default-branch commits | C-01–C-19 execution protocol |
| No carried technical debt | C-04, C-06, C-10–C-13, C-16 |

**Unmapped items:** none.

---

## 5. Test strategy

| Layer | Tests | Tools | Coverage expectation |
|---|---|---|---|
| Domain model/core | IDs, result types, repository-port contracts, invalid IDs, analytics event contract | JUnit 5 | All branch/result variants and event variants. |
| Network | endpoint, serialization, mapper validation, HTTP failure mapping, debug logging policy | JUnit 5, Ktor mock engine/fakes | Success and each recoverable failure branch. |
| Local Room | entity mapping, DAO sorting, paging, favorite persistence, authoritative reconciliation, filter persistence | JUnit 5, Room `BundledSQLiteDriver`, Paging helpers | All DAO queries and favorite/filter/reconciliation behavior; JVM-only, no emulator. |
| Repository | refresh success, stale cache, no-cache error, preservation of favorite, deletion of absent records | Fake API + Room test DB + `runTest` | All refresh outcome branches. |
| Application | use-case delegation/validation | Fake repository + `runTest` | Every use case success/failure path. |
| Presenter/ViewModel | initial refresh once, retry, stale/error/empty, detail NotFound, favorite success/failure, analytics forwarding | JUnit 5, `runTest`, Turbine, fakes | All UI state transitions and event emission. |
| UI library | stateless rendering API and reusable visual hierarchy | Compose previews only | Every public composable has at least one preview. |
| App instrumentation | labels, retry, favorite/filter behavior, navigation, activity recreation, dark mode, English/French locale, adaptive behavior, release smoke | JUnit 4 / AndroidX test / emulator | Critical user-visible behavior and rejection criteria. |

JVM unit tests use JUnit 5; Android instrumentation uses JUnit 4. Room DAO/local-source tests use `BundledSQLiteDriver` and run without an emulator. Kover generates the coverage report. Meaningful coverage of every production branch associated with B-01 through B-17 remains mandatory; coverage percentage is not a substitute for behavior tests, and failures must be tied to use cases and observable states.

---

## 6. Open questions and assumptions

1. **Network availability in review environment:** assumed available for first-refresh testing. Offline tests must never depend on it.
2. **Image loader:** this plan assumes Coil 3 has compatible Ktor network support for the selected dependency versions. C-02 must validate the exact artifact naming/version compatibility.
3. **Navigation 3 stability:** the REFERENCE catalog currently includes Navigation 3 artifacts that may be beta/RC. C-02 must use the compatible version available with TARGET's Compose/Kotlin stack and record it in `ARCHITECTURE.md`.
4. **Target application ID:** this plan retains `fr.leboncoin.androidrecruitmenttestapp`. Change only if the owner explicitly requests a new identity.
5. **Catalog deletion policy (decided):** a successful full network response is authoritative.
   Delete local rows absent from it, including previously favorite albums; failed/invalid refreshes
   preserve cache.
6. **Analytics (decided):** sealed events and `AnalyticsPort` live in domain core; application use cases emit them; `:app` selects exactly one infrastructure adapter using `BuildConfig.DEBUG` (DEBUG logger or release no-op).
7. **Default branch (decided):** keep `master` as the review/`master` branch.
8. **README naming:** TARGET currently has `../README.md`. C-19 should normalize it to `README.md` only if Git history/reviewer expectations permit.
9. **UI and presenter split (decided):** stateful Screen composables live in presenter; UI owns immutable state/action/event-handler models and stateless Content. Presenter depends on UI, never the reverse.
10. **Localization (decided):** English and French are supported in this migration; RTL is a roadmap item.
11. **Current unrelated working-tree changes:** implementation must not absorb existing `../settings.gradle.kts`, `.idea`, or Graphify-cache changes without explicit review.

---

## 7. Execution protocol for the implementation agent

1. Read `../AGENTS.md` before every chunk.
2. Execute exactly one approved chunk at a time.
3. Read every listed input before modifying any file.
4. Do not modify files outside the chunk's "Files to create/modify" list unless a build error proves a narrowly necessary update; report that deviation.
5. Write tests in the same chunk as production code.
6. Run all chunk verification commands successfully before proceeding.
7. Run `graphify update .` after code changes.
8. Commit each completed chunk on `master` using small, single-purpose commits:
   - `chore: add graphify source baseline`
   - `docs: add target agent instructions`
   - `build: create hexagonal module structure`
   - `feat: add offline album catalog`
   - `feat: add adaptive album detail navigation`
9. Do not add co-author trailers unless explicitly requested.
10. During implementation, the agent may consult the TaskMaster-KMP reference project through its Graphify knowledge graph for relevant patterns. Query the reference graph first (`graphify query`, then focused `graphify path` / `graphify explain`) and inspect source only after Graphify identifies relevant symbols/files. Treat the reference as guidance, not authority over this approved target plan.
11. Stop and report blockers rather than introducing unapproved substitutes.
12. Before C-19, ensure all previous chunk commits are present on `master`.
13. A chunk is done only when implementation, tests, Graphify refresh, and commit are complete.
14. The migration is done only when C-19 evidence proves R-14, R-15, R-16, and R-17.

---

## 8. Appendix A: `../AGENTS.md`

The proposed agent guide is delivered as the standalone file [`../AGENTS.md`](../AGENTS.md) and is installed at the TARGET root by chunk C-01. It is not duplicated here.

### Provenance

Taken from REFERENCE:

- Graphify-first investigation workflow.
- Use of Graphify query/path/explain before raw search.
- Refreshing Graphify after changes.
- Acceptance that Graphify output naturally changes.
- Hexagonal layer vocabulary.
- Koin annotation/compiler-plugin module structure.
- Paging through `Flow<PagingData<...>>`.
- Adaptive Navigation 3 list-detail model.
- Fake-oriented test approach inferred from REFERENCE graph nodes.
- The implementation agent may query the TaskMaster-KMP Graphify graph for reusable architectural patterns; target decisions in this plan remain authoritative.

Changed for TARGET:

- Removed KMP/platform-specific instructions because TARGET is native Android.
- Added Android SDK, Room, Ktor, Coil, release shrinking, and configuration-change rules.
- Added concrete protections for every SOURCE ledger issue.
- Added chunk-based migration protocol and release-gate definition.

---

## 9. Release gate checklist

| Rejection criterion | Delivering chunks | Required evidence |
|---|---|---|
| R-14 Unit tests present | C-05–C-12, C-14, C-19 | Passing `./gradlew testDebugUnitTest`; JUnit 5 JVM reports for domain, infrastructure, application, presenter, and Room `BundledSQLiteDriver` tests; JUnit 4 app instrumentation tests; Kover report generated. |
| R-15 App must not systematically crash | C-13, C-16, C-19 | Successful debug and release launch on emulator/device; list/detail/favorite flow smoke evidence; release minified artifact smoke test. |
| R-16 Configuration changes management | C-10–C-14, C-19 | Instrumentation recreation tests; manual dark mode, English/French locale, resize, and expanded-layout verification; evidence of no duplicate refresh. |
| R-17 Justification for choices | C-17, C-18, C-19 | `ARCHITECTURE.md` present and reviewed; explicit chosen/rejected alternatives; current ledger and roadmap links from README. |
