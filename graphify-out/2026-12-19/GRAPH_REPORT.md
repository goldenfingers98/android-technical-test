# Graph Report - migrated (2026-12-19)

## Corpus Check

- 102 files · ~30,025 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file (s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 162 files seen (27%) have no supported extractor and are missing from this graph
  entirely. It may look complete while representing only part of the codebase.

## Summary

- 1060 nodes · 1843 edges · 283 communities (19 shown, 264 thin omitted)
- Extraction: 99% EXTRACTED · 1% INFERRED · 0% AMBIGUOUS · INFERRED: 24 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness

- Built from commit: `12b18bbf`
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
- NavigationHost.kt
- albums/build.gradle.kts
- TrackServiceImpl
- Track
- TrackDetailUiState
- AnalyticsEvent
- presenter/build.gradle.kts
- ui/build.gradle.kts
- ui-kit/build.gradle.kts
- ComponentScan
- ComponentScan
- TrackTest.kt
- ComponentScan
- ResourceState
- Composable
- ExperimentalCoroutinesApi
- Result
- Test
- AlbumsDataModule.kt
- AlbumLocalDataSourceImplTest.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt
- Configuration
- Module
- album-local-datasource/build.gradle.kts
- album-remote-datasource/build.gradle.kts
- Configuration
- Module
- Configuration
- Module
- Configuration
- Module
- http-client/build.gradle.kts
- ResourceState

## God Nodes (most connected - your core abstractions)
1. `Track` - 75 edges
2. `AlbumsTheme()` - 28 edges
3. `ResourceState` - 27 edges
4. `AnalyticsEvent` - 26 edges
5. `TrackServiceImpl` - 25 edges
6. `TrackListViewModel` - 23 edges
7. `Navigator` - 18 edges
8. `TrackRepositoryAdapter` - 17 edges
9. `FakeTrackLocalDataSource` - 17 edges
10. `TrackingServiceImpl` - 17 edges

## Surprising Connections (you probably didn't know these)

- `TrackRepositoryAdapter` --implements--> `TrackRepositoryPort`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/repository/TrackRepositoryAdapter.kt →
  domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/TrackRepositoryPort.kt
- `TrackListViewModel` --references--> `RefreshTracksUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListViewModel.kt →
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshTracksUseCase.kt
- `SetTrackFavoriteUseCase` --references--> `TrackServicePort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetTrackFavoriteUseCase.kt →
  domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/api/TrackServicePort.kt
- `SetTrackFavoriteUseCase` --references--> `TrackingServicePort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetTrackFavoriteUseCase.kt →
  domain/tracking/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/tracking/ports/api/TrackingServicePort.kt
- `TrackDetailViewModel` --references--> `SetTrackFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailViewModel.kt →
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetTrackFavoriteUseCase.kt

## Import Cycles
- None detected.

## Communities (283 total, 264 thin omitted)

### Community 0 - "TrackDetailViewModel.kt"

Cohesion: 0.06
Nodes (16): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule, ObserveTracksUseCase,
ObserveTrackUseCase, RefreshTracksUseCase, TrackServicePort, TrackingServicePort (+8 more)

### Community 1 - "TrackListViewModel.kt"

Cohesion: 0.06
Nodes (9): Track, TrackLocalDataSource, TrackDataSource, TrackRepositoryAdapter,
FakeTrackLocalDataSource, FakeTrackRemoteDataSource, TrackRepositoryAdapterTest,
TrackLocalDataSourceImpl (+1 more)

### Community 2 - "MainActivity.kt"

Cohesion: 0.07
Nodes (7): TrackRemoteDataSource, TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto,
TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient ()

### Community 3 - "Flow"

Cohesion: 0.13
Nodes (7): TrackListItemUi, TrackChips (), TrackListRow (), TrackListRowEventHandler,
TrackListRowPreview (), TrackListRowEventHandler, TrackRowBody ()

### Community 4 - "Application"

Cohesion: 0.16
Nodes (7): AlbumFilterChips (), AppendLoadingItem (), StaleBanner (), TrackList (), TrackListBody
(), TrackListContent (), TrackListContentPreview ()

### Community 5 - "ComponentScan"

Cohesion: 0.13
Nodes (3): TrackListViewModel, FavoriteUpdateFailed, TrackListEffect

### Community 6 - "TrackDao"

Cohesion: 0.06
Nodes (8): AlbumsLocalModule, AlbumsDatabase, CatalogMetadataDao, TrackDao, CatalogMetadataEntity,
TrackEntity, TrackLocalDataSourceImplTest, ContextWrapper

### Community 8 - "app/build.gradle.kts"

Cohesion: 0.19
Nodes (4): FakeAlbumRepository, FakeNavigator, FakeTrackingPort, TrackListViewModelTest

### Community 9 - ".createViewModel"

Cohesion: 0.36
Nodes (3): FakeAlbumRepository, FakeTrackingPort, TrackDetailViewModelTest

### Community 11 - "NavigationHost.kt"
Cohesion: 0.05
Nodes (9): NavigationHost (), NavigationModule, NavigatorImpl, TrackDetailDestination,
TrackDetailScreen (), FavoriteTracksDestination, FavoriteTracksScreen (), TrackListDestination (+1
more)

### Community 12 - "albums/build.gradle.kts"
Cohesion: 0.19
Nodes (4): TrackDetailPresenterMapper, TrackDetailUi, TrackDetailHeader (), TrackDetailHeaderPreview
()

### Community 13 - "TrackServiceImpl"

Cohesion: 0.13
Nodes (7): FakeTrackingPort, FakeTrackRepository, TrackUseCasesTest, TrackServiceImpl,
FakeTrackRepository, TrackServiceImplTest, TrackingServiceImpl

### Community 16 - "TrackDetailUiState"
Cohesion: 0.27
Nodes (8): Content, Error, Loading, NotFound, TrackDetailError, FavoriteUpdateFailed, LoadFailed,
TrackDetailUiState

### Community 17 - "AnalyticsEvent"
Cohesion: 0.20
Nodes (10): Error, Idle, Loading, Refreshing, Stale, TrackListError, CatalogRefreshFailed,
FavoriteUpdateFailed (+2 more)

### Community 20 - "ui-kit/build.gradle.kts"
Cohesion: 0.18
Nodes (7): TracksFilter, All, Favorites, TrackListPresenterMapper, AlbumFilter, All, Favorites

### Community 21 - "ComponentScan"

Cohesion: 0.24
Nodes (3): TrackDetailContent (), TrackDetailContentPreview (), TrackDetailEventHandler

### Community 22 - "ComponentScan"

Cohesion: 0.26
Nodes (3): TrackThumbnail (), TrackThumbnailPreview (), TrackThumbnailUi

### Community 26 - "ResourceState"

Cohesion: 0.15
Nodes (6): ResourceStateTest, Error, Loading, NotFound, ResourceState, Success

### Community 29 - "ExperimentalCoroutinesApi"

Cohesion: 0.38
Nodes (3): ErrorContent (), ErrorContentPreview (), ErrorContentUiState

## Knowledge Gaps

- **13 isolated node (s):** `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled`, `TrackSelected`,
  `Success` (+8 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 386 node (s) total have
  ≤1 connection when file, concept and rationale nodes are included.)
- **264 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated
  nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `TrackListViewModel.kt` to `TrackDetailViewModel.kt`, `Test`,
  `MainActivity.kt`, `TrackDao`, `.createViewModel`, `TrackListViewModelTest.kt`,
  `albums/build.gradle.kts`, `TrackServiceImpl`, `TrackUseCasesTest.kt`, `ui-kit/build.gradle.kts`,
  `TrackTest.kt`, `.observeTrack`, `ResourceState`?**
  _High betweenness centrality (0.188) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite
  and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually
  correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled` to the rest of the
  system?**
  _13 weakly-connected nodes found - possible missing edges._
- **Should `TrackDetailViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.055191256830601096 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `NavigationHost.kt` to `app/build.gradle.kts`, `ComponentScan`,
  `TrackListViewModelTest.kt`, `ComponentScan`?**
  _High betweenness centrality (0.065) - this node is a cross-community bridge._
- **Should `TrackListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.060718252499074414 - nodes in this community are weakly interconnected._
- **Why does `AlbumFilter` connect `ui-kit/build.gradle.kts` to `Result`, `Application`,
  `ComponentScan`, `Configuration`, `app/build.gradle.kts`, `TrackListViewModelTest.kt`,
  `NavigationHost.kt`, `AnalyticsEvent`, `ComponentScan`, `Composable`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._