# Bug Diagnosis Report

| ID   | Issue                                         | Original State & Location                                                                                 | TARGET Correction                                                                                                                                             | TARGET Location                                            | Verification Evidence                                                                                       | Status      |
|------|-----------------------------------------------|-----------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------|------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------|-------------|
| B-01 | Obsolete catalog endpoint                     | Present (`data/.../AlbumApiService.kt` / `DataModule.kt`)                                                 | Ktor Client (`OkHttp` engine) with `https://leboncoin.github.io/` & `android-technical-test/technical-test.json`                                              | `../infrastructure/http-client`, `album-remote-datasource` | `TrackRemoteDataSourceImplTest`                                                                             | Verified    |
| B-02 | `GlobalScope` usage                           | Present (`app/.../AlbumsViewModel.kt`)                                                                    | `viewModelScope` and structured `suspend` functions                                                                                                           | `TrackListViewModel`, `TrackDetailViewModel`               | `TrackListViewModelTest`, `TrackDetailViewModelTest`                                                        | Verified    |
| B-03 | `LaunchedEffect` initial load                 | Present (`app/.../ui/AlbumsScreen.kt`)                                                                    | `ViewModel.init` + Room `PagingSource`                                                                                                                        | `TrackListViewModel`, `TrackLocalDataSourceImpl`           | `TrackListViewModelTest`, `TrackLocalDataSourceImplTest`                                                    | Verified    |
| B-04 | Concurrent refresh race                       | Present (`app/.../AlbumsViewModel.kt`)                                                                    | Single `refreshJob` cancelling previous refresh                                                                                                               | `TrackListViewModel`                                       | `TrackListViewModelTest` (`two rapid refresh calls`)                                                        | Verified    |
| B-05 | Duplicate launcher / `DetailsActivity`        | Present (`app/.../AndroidManifest.xml`, `DetailsActivity.kt`)                                             | Single `MainActivity` + Navigation 3 `TrackDetailDestination` + `ListDetailSceneStrategy`                                                                     | `app/navigation/AlbumsNavigationHost.kt`                   | `app:assembleDebug`                                                                                         | Implemented |
| B-06 | No favorite persistence                       | Missing (`app/.../AlbumDto.kt`)                                                                           | Room `TrackEntity.isFavorite` + transactional reconciliation                                                                                                  | `TrackDao`, `TrackLocalDataSourceImpl`                     | `TrackLocalDataSourceImplTest`                                                                              | Verified    |
| B-07 | Swallowed errors & `CancellationException`    | Present (`app/.../AlbumsViewModel.kt` `catch (_: Exception)`)                                             | `TrackListSyncState` (`Stale`, `Error`) + `TrackListEffect`                                                                                                   | `TrackListViewModel`, `TrackListScreen`                    | `TrackListViewModelTest`                                                                                    | Verified    |
| B-08 | HTTP logging inverted                         | Present (`data/.../DataModule.kt` `!BuildConfig.DEBUG`)                                                   | `if (BuildConfig.DEBUG)` around Ktor `Logging`                                                                                                                | `HttpClientProvider.kt`                                    | `http-client:assembleRelease`                                                                               | Verified    |
| B-09 | Context-retaining fake analytics              | Present (`app/.../utils/AnalyticsHelper.kt`)                                                              | `TrackingPort` + `DebugLoggingTrackingAdapter` / `NoOpTrackingAdapter`                                                                                        | `TrackingModule.kt`                                        | `app:assembleDebug`                                                                                         | Implemented |
| B-10 | Compose modifier reuse                        | Present (`app/.../ui/AlbumItem.kt` `modifier` on `Card` & `AsyncImage`)                                   | External `modifier` consumed once at root composable                                                                                                          | `TrackListRow.kt`, `TrackThumbnail.kt`                     | `albums:ui:compileDebugKotlin`                                                                              | Verified    |
| B-11 | Custom `User-Agent`                           | Present (`app/.../ui/AlbumItem.kt` adds `"LeboncoinApp/1.0"` to Coil image requests)                      | Remove the app-defined header and use Coil's Ktor fetcher defaults                                                                                            | `TrackThumbnail.kt`                                        | `albums:ui:compileDebugKotlin`                                                                              | Verified    |
| B-12 | Hard-coded ID labels                          | Present (`AlbumItem.kt` embeds `"Album #${album.albumId}"` and `"Track #${album.id}"` as string literals) | Use resource-backed `"Album #<albumGroupingId>"` and `"Album ID: <id>"` labels, with the grouping ID and item ID mapped explicitly                            | `strings.xml`, `AlbumChip.kt`, `TrackIdChip.kt`            | `albums:ui:compileDebugKotlin`                                                                              | Verified    |
| B-13 | Release minification                          | Unverified (`../app/build.gradle.kts`)                                                                    | `isMinifyEnabled = true`, `isShrinkResources = true`                                                                                                          | `../app/build.gradle.kts`                                  | `:app:assembleRelease` + release smoke test on Android Emulator (`sdk_gphone64_x86_64`, API 36), 2026-12-19 | Verified    |
| B-14 | Missing `consumer-rules.pro`                  | Missing (`data/build.gradle.kts`)                                                                         | `consumer-rules.pro` in Android library modules                                                                                                               | `infrastructure/albums/*`                                  | `app:assembleDebug`                                                                                         | Implemented |
| B-15 | Unvalidated DTO fields                        | Present (`data/.../AlbumDto.kt`)                                                                          | `require(...)` validation in `TrackRemoteMapper`                                                                                                              | `TrackRemoteMapper.kt`                                     | `TrackRemoteMapperTest`                                                                                     | Verified    |
| B-16 | Stale/absent catalog rows                     | Missing (`data/.../AlbumRepository.kt`)                                                                   | `TrackDao.replaceCatalogPreservingFavorites` deletes absent rows; the remote catalog is authoritative, so a successful empty response clears the local cache, favorites included. | `TrackDao.kt`, `TrackRepositoryAdapter.kt`                 | `TrackLocalDataSourceImplTest`, `TrackRepositoryAdapterTest`                                                | Verified    |
| B-17 | Domain modeling & naming (`Album` vs `Track`) | Present (`data/.../AlbumDto.kt`, `ui/AlbumItem.kt`, `app/.../PhotoApp.kt`)                                | Modeled catalog item as `Track` (`id`, `albumId`) and renamed UI/presenter types (`TrackList*`, `TrackDetail*`, `AlbumChip`, `TrackIdChip`, `TrackThumbnail`) | `domain/albums/model/Track.kt`, `presentation/albums/*`    | `TrackTest`, `TrackListViewModelTest`, `TrackDetailViewModelTest`                                           | Verified    |

## Detailed Cause & Solution

### B-01: Obsolete Catalog Endpoint
- **Original Location**: `data/src/main/java/fr/leboncoin/data/network/api/AlbumApiService.kt` & `DataModule.kt`
- **Cause**: Legacy network layer targeted `static.leboncoin.fr` using Retrofit.
- **Solution**: Replaced with Ktor Client (`OkHttp` engine) in `:infrastructure:http-client` (`HttpClientProvider.kt`) targeting `https://leboncoin.github.io/` and `android-technical-test/technical-test.json`.

### B-02: `GlobalScope` Usage
- **Original Location**: `app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/AlbumsViewModel.kt`
- **Cause**: Unstructured `GlobalScope` coroutines could outlive screens/ViewModels and leak work.
- **Solution**: All coroutine launches are scoped to `viewModelScope` in `TrackListViewModel`,
  `FavoriteTracksViewModel`, and `TrackDetailViewModel`.

### B-03: `LaunchedEffect` Initial Load
- **Original Location**: `app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/ui/AlbumsScreen.kt`
- **Cause**: Triggering `loadAlbums()` from `LaunchedEffect(Unit)` caused duplicate network requests on recomposition and configuration changes.
- **Solution**: Initial catalog refresh runs once in `TrackListViewModel.init`, while the UI
  observes Room `PagingSource` via `StateFlow<TrackListUiState>`.

### B-04: Concurrent Refresh Race
- **Original Location**: `app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/AlbumsViewModel.kt`
- **Cause**: Rapid refresh/retry taps could overlap and overwrite `syncState` out of order.
- **Solution**: `TrackListViewModel` tracks a single `refreshJob` and cancels any in-flight refresh
  before launching a new one.

### B-05: Duplicate Launcher & `DetailsActivity`
- **Original Location**: `../app/src/main/AndroidManifest.xml`, `DetailsActivity.kt`
- **Cause**: `DetailsActivity` declared a duplicate `MAIN`/`LAUNCHER` intent filter and opened a placeholder screen without passing Album ID.
- **Solution**: Single-activity host (`MainActivity`) using Navigation 3 typed `NavKey` destinations
  (`TrackListDestination`, `FavoriteTracksDestination`, `TrackDetailDestination(trackId)`) and
  `ListDetailSceneStrategy`.

### B-06: No Favorite Persistence
- **Original Location**: `data/src/main/java/fr/leboncoin/data/network/model/AlbumDto.kt`
- **Cause**: Favorite state was not persisted locally and could not survive process death or catalog refreshes.
- **Solution**: Added `isFavorite: Boolean` to `TrackEntity` in Room (`AlbumsDatabase`), updated via
  `TrackDao.setFavorite` and observed across list and detail screens.

### B-07: Swallowed Errors & `CancellationException`
- **Original Location**: `app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/AlbumsViewModel.kt` (`catch (_: Exception) { /* TODO: Handle errors */ }`)
- **Cause**: Network/database failures were swallowed by `catch (_: Exception)`, which also caught `CancellationException` and broke structured concurrency, leaving the UI with no stale/error state.
- **Solution**: Replaced with `Result` / `runCatching` in the repository, `TrackListSyncState`
  (`Loading`, `Refreshing`, `Idle`, `Stale`, `Error`) for catalog sync, and
  `TrackListEffect.FavoriteUpdateFailed` (`Channel` + `Snackbar`) for one-off action errors.

### B-08: HTTP Logging Inverted
- **Original Location**: `data/src/main/java/fr/leboncoin/data/di/DataModule.kt` (`if (!BuildConfig.DEBUG)`)
- **Cause**: Logging interceptor was enabled in release builds instead of debug builds.
- **Solution**: Ktor `Logging` plugin in `HttpClientProvider.kt` is guarded by `if (BuildConfig.DEBUG)`.

### B-09: Context-Retaining Fake Analytics
- **Original Location**: `app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/utils/AnalyticsHelper.kt`
- **Cause**: Legacy `AnalyticsHelper` retained `Context` / `SharedPreferences` for fake analytics.
- **Solution**: Extracted `:domain:tracking` (`TrackingPort`, `TrackingServicePort`) and bound `DebugLoggingTrackingAdapter` in debug vs. `NoOpTrackingAdapter` in release via `TrackingModule` (`BuildConfig.DEBUG`).

### B-10: Compose Modifier Reuse
- **Original Location**: `app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/ui/AlbumItem.kt` (caller `modifier` passed to both `Card(modifier = modifier...)` and `AsyncImage(modifier = modifier...)`)
- **Cause**: Reusing the caller's `modifier` on an inner child duplicates padding, sizing, and click constraints.
- **Solution**: External `modifier` is consumed once at each public composable root (`TrackListRow`,
  `TrackThumbnail`); internal children use independent `Modifier` instances.

### B-11: Custom `User-Agent`
- **Original Location**: `app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/ui/AlbumItem.kt`
- **Cause**: The image request added a custom `"User-Agent"` header with the value
  `"LeboncoinApp/1.0"`.
- **Solution**: Remove the custom header so Coil 3 uses `coil-network-ktor3` defaults.

### B-12: Hard-coded ID Labels

- **Original Location**: `app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/ui/AlbumItem.kt`
- **Cause**: The visible prefixes `"Album #"` and `"Track #"` are hard-coded string literals. Their
  numeric values come from different DTO fields: `album.albumId` is the Album Grouping ID, while
  `album.id` is the Album ID.
- **Solution**: Use resource-backed `"Album #<albumGroupingId>"` and `"Album ID: <id>"` labels,
  preserving the explicit distinction between the two IDs.

### B-13: Release Minification
- **Original Location**: `../app/build.gradle.kts`
- **Cause**: Release shrinking (`isMinifyEnabled = true`, `isShrinkResources = true`) can strip reflection-based or serialized types if untested.
- **Solution**: Enabled minification in `:app/build.gradle.kts` with `kotlinx-serialization` and
  Koin compile-time safety. Verified with `./gradlew :app:assembleRelease` and a release smoke test
  on an Android Emulator (`sdk_gphone64_x86_64`, API 36) on 2026-12-19: the app launched, loaded the
  catalog, and retained a favorite after force-stop and relaunch.

### B-14: Missing `consumer-rules.pro`
- **Original Location**: `data/build.gradle.kts`
- **Cause**: Android library modules without `consumer-rules.pro` risk stripping required classes in consuming release builds.
- **Solution**: Ensured `consumer-rules.pro` exists in `album-data`, `album-local-datasource`, and `album-remote-datasource`.

### B-15: Unvalidated DTO Fields
- **Original Location**: `data/src/main/java/fr/leboncoin/data/network/model/AlbumDto.kt`
- **Cause**: Blank titles, blank URLs, or non-positive IDs from malformed JSON could propagate into the UI.
- **Solution**: `TrackRemoteMapper.map` validates `id > 0`, `albumId > 0`, and non-blank `title`,
  `url`, `thumbnailUrl` via `require(...)`.

### B-16: Stale/Absent Catalog Rows
- **Original Location**: `data/src/main/java/fr/leboncoin/data/repository/AlbumRepository.kt`
- **Cause**: Incremental upserts without deletion leave removed remote items in the local cache indefinitely.
- **Solution**: `TrackDao.replaceCatalogPreservingFavorites` runs in `@Transaction`, clearing absent
  rows (even if favorite) while preserving `isFavorite` for retained IDs. The remote catalog is
  authoritative: a successful empty response clears the local cache, favorites included.

### B-17: Domain Modeling & Naming (`Album` vs `Track`)
- **Original Location**: `data/src/main/java/fr/leboncoin/data/network/model/AlbumDto.kt`, `app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/ui/AlbumItem.kt`
- **Cause**: Each JSON item represents a `Track` belonging to an album (`albumId`), not an `Album`
  itself. Modeling it as `Album(id, albumGroupingId)` obscured the real domain relationship.
  Application name gives the intent of a photo gallery app which could be misleading.
- **Solution**: Refactored the domain model to `Track(id, albumId, ...)` and aligned UI/presenter types (`TrackList*`, `TrackDetail*`, `AlbumChip`, `TrackIdChip`, `TrackThumbnail`).
