# Architecture

## 1. Overview & Hexagonal Layering

This repository implements the Leboncoin Albums technical test as a native Android application using **Hexagonal Architecture** with feature-oriented modules. Dependencies flow strictly inward toward `domain`:

Gradle module and package paths retain `albums` as the feature boundary; catalog records are named
`Track` because each remote row represents a track, with `albumId` identifying its album grouping.

```text
app -> presentation, application, infrastructure
presentation:albums:presenter -> presentation:albums:ui, presentation:ui-kit, application:albums, domain
presentation:albums:ui -> presentation:ui-kit
application:albums -> domain:albums:core, domain:tracking:core
infrastructure:albums:album-data -> domain:albums:core, domain:albums:model, domain:common
infrastructure:albums:album-local-datasource -> infrastructure:albums:album-data, domain:albums:model
infrastructure:albums:album-remote-datasource -> infrastructure:albums:album-data, infrastructure:http-client, domain:albums:model
```

### Layer Roles

- **Domain (`:domain:albums:model`, `:domain:albums:core`, `:domain:tracking:model`,
  `:domain:tracking:core`, `:domain:common`)**: Pure Kotlin/JVM modules. Own domain models (`Track`,
  `AnalyticsEvent`), inbound API ports (`TrackServicePort`, `TrackingServicePort`), outbound SPI
  ports (`TrackRepositoryPort`, `TrackingPort`), and domain services (`TrackServiceImpl`,
  `TrackingServiceImpl`). No Android, Room, Ktor, or Compose imports.
- **Application (`:application:albums`)**: Pure Kotlin/JVM module. Owns single-purpose use cases
  (`ObserveTracksUseCase`, `ObserveFavoriteTracksUseCase`, `RefreshTracksUseCase`,
  `ObserveTrackUseCase`, `SetTrackFavoriteUseCase`), orchestrating `TrackServicePort` and
  `TrackingServicePort`.
- **Infrastructure (`:infrastructure:http-client`, `:infrastructure:albums:album-data`,
  `:infrastructure:albums:album-local-datasource`,
  `:infrastructure:albums:album-remote-datasource`)**: Implements outbound ports. `album-data` owns
  `TrackDataSource` / `TrackLocalDataSource` / `TrackRemoteDataSource` contracts and
  `TrackRepositoryAdapter`.
- **Presentation (`:presentation:ui-kit`, `:presentation:albums:ui`, `:presentation:albums:presenter`)**:
  - **Pattern (MVVM + Unidirectional Data Flow / UDF)**: Each screen is split into a stateful `*Screen` + `ViewModel` in `albums:presenter` and a stateless `*Content` in `albums:ui`. The `ViewModel` implements the `@Stable` `*EventHandler` contract, exposes a single `StateFlow<UiState>` (combined via `stateIn(WhileSubscribed(5_000))`), and emits one-off side effects (such as snackbar errors) through a `Channel`-backed `Flow<Effect>`. User actions flow up through `*EventHandler` methods, and immutable `@Immutable` UI state flows down to stateless composables.
  - `ui-kit`: Shared `AlbumsTheme` (dynamic color on Android 12+), `Navigator` interface, and `LoadingContent` / `ErrorContent` / `EmptyContent`.
  - `albums:ui`: Stateless `@Composable` views, widgets, components, `@Immutable` UI states
    (`TrackListUiState`, `TrackDetailUiState`), `TrackListFilter`, and `@Stable` event-handler
    interfaces (`TrackListEventHandler`, `TrackDetailEventHandler`).
  - `albums:presenter`: ViewModels (`TrackListViewModel`, `FavoriteTracksViewModel`, `TrackDetailViewModel`), `NavKey` destinations (`TrackListDestination`, `FavoriteTracksDestination`, `TrackDetailDestination`), and stateful `*Screen` composables.
- **Composition Root (`:app`)**: `AlbumsApp` (`@KoinApplication`), `MainActivity` (single launcher activity), `NavigationHost` (Navigation 3 + Material 3 Adaptive `ListDetailSceneStrategy`), `NavigatorImpl`, `NavigationModule`, and `TrackingModule`.

## 2. Technology & Pattern Decisions (Chosen vs. Rejected)

| Decision                 | Chosen                                                                                                                                    | Rejected Alternative                                                            | Rationale                                                                                                                                                                                                                                                                                      |
|--------------------------|-------------------------------------------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **DI**                   | Koin 4.2 + Koin Compiler Plugin (`@KoinApplication`, `@Configuration`, `@Single`, `@Factory`, `@KoinViewModel`)                           | Manual service locator (`AppDependenciesProvider`) / Hilt                       | Compile-time `strictSafety` graph verification with zero reflection and clean multi-module `@Configuration` discovery.                                                                                                                                                                         |
| **Networking**           | Ktor Client (`OkHttp` engine) in `:infrastructure:http-client`                                                                            | Retrofit + custom OkHttp interceptors                                           | Multiplatform-aligned, explicit `HttpTimeout`, `expectSuccess = true`, `ContentNegotiation` (`ignoreUnknownKeys = true`), and debug-only `Logging` (`BuildConfig.DEBUG`).                                                                                                                      |
| **Persistence**          | Room (`AlbumsDatabase`) with `BundledSQLiteDriver`                                                                                        | In-memory / Retrofit-only cache                                                 | Offline-first single source of truth; transactional catalog reconciliation (`@Transaction`) preserves local favorites for retained IDs while deleting absent catalog rows. A successful empty response clears all rows, including favorites, because the full remote catalog is authoritative. |
| **Paging**               | Room `PagingSource` -> `Pager(PagingConfig(pageSize = 30, prefetchDistance = 10))` -> `Flow<PagingData<Track>>`                           | `RemoteMediator`                                                                | The remote endpoint returns the full catalog in a single JSON payload; `RemoteMediator` adds unnecessary page-key complexity for a non-paginated API.                                                                                                                                          |
| **Navigation**           | Navigation 3 typed `NavKey` destinations + `ListDetailSceneStrategy` + `Navigator`                                                        | Separate `DetailsActivity` / untyped string routes                              | Single-activity adaptive list-detail layout on compact and expanded windows, carrying only the selected item's `trackId: Long`.                                                                                                                                                                |
| **State & Lifecycle**    | Single `StateFlow<UiState>` via `combine` + `stateIn(WhileSubscribed(5_000))`, ViewModel-held filter state, `Channel` for one-off effects | `LaunchedEffect` initial loads / `GlobalScope` / boolean loading flags          | The filter survives configuration changes while the ViewModel is retained, but resets after process death; initial refresh runs from `ViewModel.init` and one-off action errors remain separate from catalog sync state.                                                                       |
| **Images**               | Coil 3 + `coil-network-ktor3` with `ic_album_placeholder`                                                                                 | Custom `User-Agent` headers / Glide                                             | Shares the Ktor stack, respects default caching, and avoids server-side User-Agent blocking.                                                                                                                                                                                                   |
| **Analytics / Tracking** | `:domain:tracking` (`TrackingPort`, `TrackingServicePort`) + `BuildConfig.DEBUG` switch in `TrackingModule`                               | `SharedPreferences`-backed fake analytics / Context-retaining `AnalyticsHelper` | Zero Context/Activity retention; `DebugLoggingTrackingAdapter` in debug, `NoOpTrackingAdapter` in release.                                                                                                                                                                                     |

## 3. Bug & Trap Mapping (B-01 through B-17)

- **B-01**: Replaced Retrofit/custom interceptor with Ktor in `:infrastructure:http-client` and
  `TrackRemoteDataSourceImpl`.
- **B-02**: Removed `GlobalScope`; all coroutines use `viewModelScope` or structured `suspend` calls.
- **B-03**: Replaced `LaunchedEffect` initial load with `ViewModel.init`. Room remains the catalog
  source of truth; filter selection is held in the ViewModel, survives configuration changes, and
  resets after process death.
- **B-04**: `TrackListViewModel` tracks a single `refreshJob` and cancels prior in-flight refreshes.
- **B-05**: Replaced `DetailsActivity` with typed Navigation 3 `TrackDetailDestination(trackId)` and
  `ListDetailSceneStrategy`.
- **B-06**: Favorites are persisted in Room (`TrackEntity.isFavorite`) and shared between list and
  detail.
- **B-07**: Explicit `TrackListSyncState` (`Loading`, `Refreshing`, `Idle`, `Stale`, `Error`) and
  `TrackListEffect` (`FavoriteUpdateFailed`).
- **B-08**: Ktor `Logging` is gated on `BuildConfig.DEBUG`.
- **B-09**: `TrackingModule` uses `NoOpTrackingAdapter` in release, with no Context or
  `SharedPreferences` retention.
- **B-10**: Public composables consume the caller's `modifier` once at the root.
- **B-11**: Coil image requests use the Ktor fetcher without a custom `User-Agent`.
- **B-12**: UI uses resource-backed `"Album #<albumGroupingId>"` and `"Album ID: <id>"` labels.
- **B-13**: Release minification and resource shrinking are enabled in `:app`.
- **B-14**: Android library modules provide `consumer-rules.pro`.
- **B-15**: `TrackRemoteMapper` validates IDs and required text fields from the response.
- **B-16**: `TrackDao.replaceCatalogPreservingFavorites` reconciles the full catalog, deleting
  absent rows and preserving favorites for retained IDs. The remote catalog is authoritative: a
  successful empty response clears the local cache, favorites included.
- **B-17**: The catalog item is modeled as `Track(id, albumId, ...)`, with matching Track-named UI
  and presenter types.

## 4. SDK & Testing Strategy
- `compileSdk = 37`, `targetSdk = 37`, `minSdk = 24`, JVM toolchain `17`.
- JVM unit tests cover domain models/services, Ktor `MockEngine` + mapper validation, Room
  persistence (`BundledSQLiteDriver` on JVM), `TrackRepositoryAdapter` fakes, use cases, and
  `TrackListViewModel` / `TrackDetailViewModel` (`StandardTestDispatcher`, `Turbine`).
