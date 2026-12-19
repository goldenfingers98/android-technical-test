# Graph Report - migrated  (2026-12-19)

## Corpus Check

- 103 files · ~30,921 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file(s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 163 files seen (27%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary

- 917 nodes · 2029 edges · 101 communities (21 shown, 80 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 69 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness

- Built from commit: `3266e76b`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- TrackDetailHeader.kt
- TrackRepositoryAdapter
- NavigationHost.kt
- TrackRemoteDataSourceImplTest.kt
- TrackListRow.kt
- TrackListContent.kt
- TrackLocalDataSourceImplTest.kt
- TrackListViewModel.kt
- TrackDetailViewModel.kt
- .createViewModel
- TrackServiceImpl
- TrackServiceImpl
- FakeAlbumRepository
- AlbumFilter
- TrackServicePort
- TrackDetailContent.kt
- AlbumsTheme
- AnalyticsEvent
- AlbumChip.kt
- FavoriteTracksViewModel.kt
- TrackListViewModelTest.kt
- ComponentScan
- TrackDao
- FavoriteHeart.kt
- AnalyticsEvent
- TrackLocalDataSource
- TrackDetailUiState
- TrackLocalDataSourceImpl.kt
- ExperimentalCoroutinesApi
- TrackRemoteDataSource
- Track
- .`initial paging flow observes only favorite tracks`
- MainDispatcherRule
- ResourceStateTest.kt
- TrackDetailUi
- AlbumsDatabase
- TrackListEventHandler
- EmptyContent.kt
- TrackListScreen.kt
- CatalogMetadataDao
- AlbumsDomainModule.kt
- TrackingDomainModule.kt
- AlbumsDataModule.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumsPresenterModule.kt
- TrackingModule.kt
- ResourceState
- TrackEntity
- TrackDetailEventHandler
- TrackRepositoryPort
- TrackListEventHandler
- SetTrackFavoriteUseCase
- ObserveFavoriteTracksUseCase.kt
- TrackTest.kt
- LoadingContent.kt
- ObserveTracksUseCase.kt
- TrackIdChip.kt

## God Nodes (most connected - your core abstractions)

1. `Track` - 90 edges
2. `AnalyticsEvent` - 32 edges
3. `TrackServiceImpl` - 31 edges
4. `ResourceState` - 27 edges
5. `TrackListViewModel` - 23 edges
6. `TrackRepositoryAdapter` - 21 edges
7. `TrackingServiceImpl` - 20 edges
8. `FakeTrackLocalDataSource` - 20 edges
9. `Navigator` - 20 edges
10. `TrackingPort` - 20 edges

## Surprising Connections (you probably didn't know these)
- `NavigationHost()` --calls--> `EmptyContent()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt
- `FakeTrackRepository` --implements--> `TrackRepositoryPort`  [EXTRACTED]
  application/albums/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/TrackUseCasesTest.kt →
  domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/TrackRepositoryPort.kt
- `FakeTrackingPort` --implements--> `TrackingPort`  [EXTRACTED]
  application/albums/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/TrackUseCasesTest.kt →
  domain/tracking/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/tracking/ports/spi/TrackingPort.kt
- `ThrowingTrackingPort` --implements--> `TrackingPort`  [EXTRACTED]
  application/albums/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/TrackUseCasesTest.kt →
  domain/tracking/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/tracking/ports/spi/TrackingPort.kt
- `TrackRepositoryAdapter` --implements--> `TrackRepositoryPort`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/repository/TrackRepositoryAdapter.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/TrackRepositoryPort.kt

## Import Cycles
- None detected.

## Communities (101 total, 80 thin omitted)

### Community 0 - "TrackDetailHeader.kt"

Cohesion: 0.19
Nodes (3): TrackThumbnail (), TrackThumbnailPreview (), TrackThumbnailUi

### Community 1 - "TrackRepositoryAdapter"
Cohesion: 0.21
Nodes (4): TrackRepositoryAdapter, FakeTrackLocalDataSource, FakeTrackRemoteDataSource, TrackRepositoryAdapterTest

### Community 2 - "NavigationHost.kt"
Cohesion: 0.05
Nodes (8): NavigationHost(), NavigationModule, NavigatorImpl, TrackDetailDestination, TrackDetailScreen(), FavoriteTracksDestination, FavoriteTracksScreen(), Navigator

### Community 3 - "TrackRemoteDataSourceImplTest.kt"

Cohesion: 0.07
Nodes (6): TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto,
TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient ()

### Community 4 - "TrackListRow.kt"

Cohesion: 0.15
Nodes (7): TrackListItemUi, TrackChips(), TrackListRow(), TrackListRowEventHandler, TrackListRowPreview(), TrackListRowEventHandler, TrackRowBody()

### Community 5 - "TrackListContent.kt"
Cohesion: 0.13
Nodes (7): AppendLoadingItem (), StaleBanner (), TrackList (), TrackListBody (), TrackListContent
(), TrackListContentPreview (), TrackListFilterChips ()

### Community 7 - "TrackListViewModel.kt"

Cohesion: 0.11
Nodes (3): TrackListViewModel, FavoriteUpdateFailed, TrackListEffect

### Community 9 - ".createViewModel"

Cohesion: 0.11
Nodes (5): FakeNavigator, FakeTrackingPort, FakeTrackRepository, MainDispatcherRule,
TrackListViewModelTest

### Community 10 - "TrackServiceImpl"

Cohesion: 0.17
Nodes (6): RefreshTracksUseCase, FakeTrackingPort, FakeTrackRepository, ThrowingTrackingPort,
TrackUseCasesTest, TrackServiceImpl

### Community 12 - "FakeAlbumRepository"
Cohesion: 0.16
Nodes (3): FakeTrackingPort, FakeTrackRepository, TrackDetailViewModelTest

### Community 13 - "AlbumFilter"
Cohesion: 0.22
Nodes (10): Error, Idle, Loading, Refreshing, Stale, TrackListError, CatalogRefreshFailed, FavoriteUpdateFailed (+2 more)

### Community 15 - "TrackDetailContent.kt"

Cohesion: 0.24
Nodes (3): TrackDetailContent(), TrackDetailContentPreview(), TrackDetailEventHandler

### Community 16 - "AlbumsTheme"

Cohesion: 0.18
Nodes (3): CustomChip(), CustomChipPreview(), AlbumsTheme()

### Community 25 - "AnalyticsEvent"

Cohesion: 0.14
Nodes (11): TrackingPort, TrackingServiceImpl, CapturingTrackingPort, ThrowingTrackingPort,
TrackingServiceImplTest, AnalyticsEvent, CatalogRefreshed, CatalogViewed (+3 more)

### Community 27 - "TrackDetailUiState"
Cohesion: 0.27
Nodes (8): Content, Error, Loading, NotFound, TrackDetailError, FavoriteUpdateFailed, LoadFailed, TrackDetailUiState

### Community 29 - "ExperimentalCoroutinesApi"

Cohesion: 0.38
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

### Community 32 - ".`initial paging flow observes only favorite tracks`"
Cohesion: 0.21
Nodes (3): FakeNavigator, FakeTrackingPort, FavoriteTracksViewModelTest

### Community 36 - "TrackDetailUi"

Cohesion: 0.24
Nodes (4): TrackDetailPresenterMapper, TrackDetailUi, TrackDetailHeader (), TrackDetailHeaderPreview
()

### Community 38 - "TrackListEventHandler"

Cohesion: 0.17
Nodes (4): TrackListEventHandler, TrackListFilter, All, Favorites

### Community 51 - "TrackingModule.kt"

Cohesion: 0.24
Nodes (3): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule

### Community 53 - "ResourceState"

Cohesion: 0.21
Nodes (6): ObserveTrackUseCase, Error, Loading, NotFound, ResourceState, Success

## Knowledge Gaps

- **12 isolated node (s):** `Success`, `CatalogRefreshed`, `CatalogViewed`, `FavoriteCatalogViewed`,
  `FavoriteToggled` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 190 node (s) total have
  ≤1 connection when file, concept and rationale nodes are included.)
- **80 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated
  nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `TrackRepositoryAdapter`,
  `TrackRemoteDataSourceImplTest.kt`, `TrackLocalDataSourceImplTest.kt`, `.createViewModel`,
  `TrackServiceImpl`, `TrackServiceImpl`, `FakeAlbumRepository`, `TrackServicePort`,
  `TrackRepositoryAdapter.kt`, `FavoriteTracksViewModel.kt`, `TrackListViewModelTest.kt`,
  `TrackLocalDataSource`, `TrackLocalDataSourceImpl.kt`, `TrackRemoteDataSource`,
  `ResourceStateTest.kt`, `TrackDetailUi`, `ResourceState`, `TrackEntity`, `TrackRepositoryPort`,
  `SetTrackFavoriteUseCase`, `ObserveFavoriteTracksUseCase.kt`, `TrackTest.kt`,
  `ObserveTracksUseCase.kt`, `TrackServiceImpl.kt`?**
  _High betweenness centrality (0.280) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Success`, `CatalogRefreshed`, `CatalogViewed` to the rest of the system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `NavigationHost.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.05310734463276836 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `NavigationHost.kt` to `.`initial paging flow observes only
  favorite tracks``, `TrackListViewModel.kt`, `.createViewModel`, `FavoriteTracksViewModel.kt`,
  `TrackListViewModelTest.kt`?**
  _High betweenness centrality (0.093) - this node is a cross-community bridge._
- **Are the 8 inferred relationships involving `TrackServiceImpl` (e.g. with `.`
  ObserveFavoriteTracksUseCase delegates to favorites and tracks FavoriteCatalogViewed`()` and `.`
  ObserveTracksUseCase delegates to all tracks and tracks CatalogViewed`()`) actually correct?**
  _`TrackServiceImpl` has 8 INFERRED edges - model-reasoned connections that need verification._
- **Should `TrackRemoteDataSourceImplTest.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.06848357791754019 - nodes in this community are weakly interconnected._