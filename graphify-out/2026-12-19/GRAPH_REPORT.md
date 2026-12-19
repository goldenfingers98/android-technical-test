# Graph Report - migrated (2026-12-19)

## Corpus Check

- 102 files · ~30,154 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file (s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 162 files seen (27%) have no supported extractor and are missing from this graph
  entirely. It may look complete while representing only part of the codebase.

## Summary

- 1060 nodes · 1852 edges · 284 communities (19 shown, 265 thin omitted)
- Extraction: 99% EXTRACTED · 1% INFERRED · 0% AMBIGUOUS · INFERRED: 26 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness

- Built from commit: `0110e96b`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- TrackDetailViewModel.kt
- TrackListViewModel.kt
- MainActivity.kt
- Flow
- Application
- ComponentScan
- TrackDao
- gradlew
- app/build.gradle.kts
- .createViewModel
- TrackListViewModelTest.kt
- albums/build.gradle.kts
- TrackServiceImpl
- TrackUseCasesTest.kt
- Track
- TrackDetailUiState
- AnalyticsEvent
- presenter/build.gradle.kts
- ui/build.gradle.kts
- ui-kit/build.gradle.kts
- ComponentScan
- ComponentScan
- TrackTest.kt
- .observeTrack
- ComponentScan
- ResourceState
- Result
- Composable
- ExperimentalCoroutinesApi
- Single
- Test
- Result
- LoadingContent.kt
- Test
- AlbumsDataModule.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt
- Configuration
- Module
- TracksUseCaseModule.kt
- AlbumsDomainModule.kt
- album-local-datasource/build.gradle.kts
- album-remote-datasource/build.gradle.kts
- Configuration
- Module
- Configuration
- Configuration

## God Nodes (most connected - your core abstractions)
1. `Track` - 75 edges
2. `AlbumsTheme()` - 28 edges
3. `AnalyticsEvent` - 26 edges
4. `ResourceState` - 26 edges
5. `TrackServiceImpl` - 25 edges
6. `TrackListViewModel` - 23 edges
7. `FakeTrackLocalDataSource` - 18 edges
8. `TrackRepositoryAdapter` - 18 edges
9. `Navigator` - 18 edges
10. `TrackingServiceImpl` - 17 edges

## Surprising Connections (you probably didn't know these)
- `TrackDetailViewModel` --references--> `SetTrackFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailViewModel.kt →
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetTrackFavoriteUseCase.kt
- `FavoriteTracksViewModel` --references--> `SetTrackFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/favorites/FavoriteTracksViewModel.kt →
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetTrackFavoriteUseCase.kt
- `TrackListViewModel` --references--> `SetTrackFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListViewModel.kt →
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetTrackFavoriteUseCase.kt
- `TrackListViewModel` --references--> `RefreshTracksUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListViewModel.kt →
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshTracksUseCase.kt
- `FakeTrackingPort` --implements--> `TrackingPort`  [EXTRACTED]
  presentation/albums/presenter/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailViewModelTest.kt →
  domain/tracking/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/tracking/ports/spi/TrackingPort.kt

## Import Cycles
- None detected.

## Communities (284 total, 265 thin omitted)

### Community 0 - "TrackDetailViewModel.kt"

Cohesion: 0.05
Nodes (21): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule, ObserveTracksUseCase,
ObserveTrackUseCase, RefreshTracksUseCase, SetTrackFavoriteUseCase, FakeTrackingPort (+13 more)

### Community 1 - "TrackListViewModel.kt"

Cohesion: 0.08
Nodes (9): ResourceStateTest, Track, TrackLocalDataSource, TrackRemoteDataSource, TrackDataSource,
TrackRepositoryAdapter, FakeTrackLocalDataSource, FakeTrackRemoteDataSource (+1 more)

### Community 2 - "MainActivity.kt"

Cohesion: 0.05
Nodes (8): NavigationHost (), NavigationModule, NavigatorImpl, TrackDetailDestination,
TrackDetailScreen (), FavoriteTracksDestination, FavoriteTracksScreen (), Navigator

### Community 3 - "Flow"

Cohesion: 0.07
Nodes (6): TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto,
TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient ()

### Community 4 - "Application"

Cohesion: 0.13
Nodes (7): TrackListItemUi, TrackChips (), TrackListRow (), TrackListRowEventHandler,
TrackListRowPreview (), TrackListRowEventHandler, TrackRowBody ()

### Community 5 - "ComponentScan"

Cohesion: 0.17
Nodes (7): AlbumFilterChips (), AppendLoadingItem (), StaleBanner (), TrackList (), TrackListBody
(), TrackListContent (), TrackListContentPreview ()

### Community 7 - "gradlew"
Cohesion: 0.13
Nodes (3): TrackListViewModel, FavoriteUpdateFailed, TrackListEffect

### Community 8 - "app/build.gradle.kts"

Cohesion: 0.13
Nodes (9): TrackDetailViewModel, Content, Error, Loading, NotFound, TrackDetailError,
FavoriteUpdateFailed, LoadFailed (+1 more)

### Community 9 - ".createViewModel"
Cohesion: 0.19
Nodes (4): FakeAlbumRepository, FakeNavigator, FakeTrackingPort, TrackListViewModelTest

### Community 10 - "TrackListViewModelTest.kt"

Cohesion: 0.26
Nodes (3): TrackServiceImpl, FakeTrackRepository, TrackServiceImplTest

### Community 12 - "albums/build.gradle.kts"

Cohesion: 0.11
Nodes (5): Error, Loading, NotFound, ResourceState, Success

### Community 14 - "TrackUseCasesTest.kt"

Cohesion: 0.21
Nodes (3): FakeAlbumRepository, FakeTrackingPort, TrackDetailViewModelTest

### Community 15 - "Track"

Cohesion: 0.18
Nodes (3): TrackDetailContent (), TrackDetailContentPreview (), TrackDetailEventHandler

### Community 16 - "TrackDetailUiState"
Cohesion: 0.19
Nodes (3): CustomChip (), CustomChipPreview (), AlbumsTheme ()

### Community 18 - "presenter/build.gradle.kts"

Cohesion: 0.21
Nodes (3): TrackThumbnail (), TrackThumbnailPreview (), TrackThumbnailUi

### Community 19 - "ui/build.gradle.kts"

Cohesion: 0.23
Nodes (4): TrackDetailPresenterMapper, TrackDetailUi, TrackDetailHeader (), TrackDetailHeaderPreview
()

### Community 21 - "ComponentScan"
Cohesion: 0.20
Nodes (10): Error, Idle, Loading, Refreshing, Stale, TrackListError, CatalogRefreshFailed,
FavoriteUpdateFailed (+2 more)

### Community 23 - "TrackTest.kt"
Cohesion: 0.18
Nodes (7): TracksFilter, All, Favorites, TrackListPresenterMapper, AlbumFilter, All, Favorites

### Community 29 - "ExperimentalCoroutinesApi"
Cohesion: 0.38
Nodes (3): ErrorContent (), ErrorContentPreview (), ErrorContentUiState

## Knowledge Gaps

- **13 isolated node (s):** `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled`, `TrackSelected`,
  `Success` (+8 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 384 node (s) total have
  ≤1 connection when file, concept and rationale nodes are included.)
- **265 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated
  nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `TrackListViewModel.kt` to `TrackDetailViewModel.kt`, `Result`,
  `AlbumsDataModule.kt`, `AlbumLocalDataSourceImplTest.kt`, `Flow`, `TrackDao`,
  `TrackListViewModelTest.kt`, `NavigationHost.kt`, `albums/build.gradle.kts`,
  `TrackUseCasesTest.kt`, `ui/build.gradle.kts`, `TrackTest.kt`, `ComponentScan`, `Single`?**
  _High betweenness centrality (0.193) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite
  and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually
  correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled` to the rest of the
  system?**
  _13 weakly-connected nodes found - possible missing edges._
- **Should `TrackDetailViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.050957481337228175 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `MainActivity.kt` to `.createViewModel`, `NavigationHost.kt`,
  `Composable`, `gradlew`?**
  _High betweenness centrality (0.048) - this node is a cross-community bridge._
- **Should `TrackListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.07667900581702802 - nodes in this community are weakly interconnected._
- **Why does `AlbumsTheme()` connect `TrackDetailUiState` to `LoadingContent.kt`, `Application`,
  `AlbumRemoteModule.kt`, `HttpClientModule.kt`, `ComponentScan`, `Configuration`, `Track`,
  `AnalyticsEvent`, `presenter/build.gradle.kts`, `ui/build.gradle.kts`, `.observeTrack`,
  `ExperimentalCoroutinesApi`?**
  _High betweenness centrality (0.047) - this node is a cross-community bridge._