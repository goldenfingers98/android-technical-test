# Graph Report - migrated  (2026-12-18)

## Corpus Check

- 100 files · ~24,212 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file(s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 160 files seen (28%) have no supported extractor and are missing from this graph
  entirely. It may look complete while representing only part of the codebase.

## Summary

- 1023 nodes · 1750 edges · 280 communities (17 shown, 263 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 39 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness

- Built from commit: `0be8b5fe`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- TrackDetailViewModel.kt
- TrackListViewModel.kt
- MainActivity.kt
- TrackListViewModelTest.kt
- TrackRepositoryAdapter
- TrackRemoteDataSourceImplTest.kt
- SetTrackFavoriteUseCase
- AlbumsPresenterModule
- TrackDetailContent.kt
- AlbumsDomainModule.kt
- AlbumsDataModule.kt
- AlbumLocalDataSourceImplTest.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt
- NavigationHost.kt
- TrackDao
- TrackDetailUi
- Track
- AlbumsDatabase
- AlbumChip.kt
- TrackServiceImpl
- TrackListContent.kt
- FavoriteHeart.kt
- TrackDetailHeader.kt
- TrackRepositoryAdapterTest.kt
- TrackLocalDataSourceImpl
- TrackListRow.kt
- TrackListUiState
- CatalogMetadataDao
- TrackLocalDataSourceImplTest.kt
- TrackRepositoryPort
- TrackLocalDataSource
- TrackListEventHandler
- TrackRemoteDataSource
- TracksUseCaseModule.kt
- TrackingDomainModule.kt
- TrackDetailEventHandler
- ObserveTrackUseCase
- AnalyticsEvent
- TrackListItemUi
- ResourceStateTest.kt
- FavoriteTracksViewModel.kt
- TrackLocalMapper
- AlbumsTheme
- AlbumFilter
- TrackListEffect

## God Nodes (most connected - your core abstractions)
1. `Track` - 71 edges
2. `AlbumsTheme()` - 26 edges
3. `AnalyticsEvent` - 24 edges
4. `TrackListViewModel` - 23 edges
5. `Navigator` - 18 edges
6. `TrackServiceImpl` - 17 edges
7. `AlbumFilter` - 17 edges
8. `TrackDao` - 17 edges
9. `SetTrackFavoriteUseCase` - 16 edges
10. `TrackRepositoryPort` - 15 edges

## Surprising Connections (you probably didn't know these)
- `NavigationHost()` --calls--> `EmptyContent()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt
- `TrackDetailViewModel` --references--> `SetTrackFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailViewModel.kt →
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetTrackFavoriteUseCase.kt
- `TrackListViewModel` --references--> `RefreshTracksUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListViewModel.kt →
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshTracksUseCase.kt
- `TrackListViewModel` --references--> `SetTrackFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListViewModel.kt →
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetTrackFavoriteUseCase.kt
- `FakeTrackRepository` --implements--> `TrackRepositoryPort`  [EXTRACTED]
  application/albums/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/TrackUseCasesTest.kt →
  domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/TrackRepositoryPort.kt

## Import Cycles
- None detected.

## Communities (280 total, 263 thin omitted)

### Community 0 - "TrackDetailViewModel.kt"

Cohesion: 0.13
Nodes (9): TrackDetailViewModel, Content, Error, Loading, NotFound, TrackDetailError,
FavoriteUpdateFailed, LoadFailed (+1 more)

### Community 9 - "TrackListViewModelTest.kt"

Cohesion: 0.08
Nodes (4): FakeAlbumRepository, FakeTrackingPort, TrackDetailViewModelTest, MainDispatcherRule

### Community 15 - "TrackRepositoryAdapter"

Cohesion: 0.40
Nodes (4): TrackRepositoryAdapter, FakeTrackLocalDataSource, FakeTrackRemoteDataSource,
TrackRepositoryAdapterTest

### Community 16 - "TrackRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (6): TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto, TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient()

### Community 17 - "SetTrackFavoriteUseCase"

Cohesion: 0.14
Nodes (5): ObserveTracksUseCase, RefreshTracksUseCase, SetTrackFavoriteUseCase, TrackServicePort,
TrackingServicePort

### Community 31 - "TrackDetailContent.kt"

Cohesion: 0.19
Nodes (5): TrackDetailContent (), TrackDetailContentPreview (), TrackDetailEventHandler,
EmptyContent (), EmptyContentPreview ()

### Community 36 - "AlbumLocalDataSourceImplTest.kt"
Cohesion: 0.12
Nodes (5): ConfigurationChangeTest, FakeAlbumRepository, FakeNavigator, FakeTrackingPort, TrackListViewModelTest

### Community 52 - "NavigationHost.kt"

Cohesion: 0.05
Nodes (8): NavigationHost (), NavigationModule, NavigatorImpl, TrackDetailDestination,
TrackDetailScreen (), FavoriteTracksDestination, FavoriteTracksScreen (), Navigator

### Community 66 - "TrackServiceImpl"

Cohesion: 0.41
Nodes (5): FakeTrackingPort, FakeTrackRepository, TrackUseCasesTest, TrackServiceImpl,
TrackingServiceImpl

### Community 67 - "TrackListContent.kt"

Cohesion: 0.06
Nodes (16): TrackListDestination, TrackListScreen (), AlbumFilterChips (), AppendLoadingItem (),
StaleBanner (), TrackList (), TrackListRowEventHandler, TrackListBody () (+8 more)

### Community 79 - "TrackDetailHeader.kt"
Cohesion: 0.15
Nodes (5): TrackThumbnail (), TrackThumbnailPreview (), TrackThumbnailUi, TrackDetailHeader (),
TrackDetailHeaderPreview ()

### Community 85 - "TrackListRow.kt"

Cohesion: 0.11
Nodes (7): TrackListItemUi, TrackChips (), TrackListRow (), TrackListRowEventHandler,
TrackListRowPreview (), TrackListRowEventHandler, TrackRowBody ()

### Community 94 - "TrackListUiState"
Cohesion: 0.20
Nodes (10): Error, Idle, Loading, Refreshing, Stale, TrackListError, CatalogRefreshFailed, FavoriteUpdateFailed (+2 more)

### Community 264 - "AnalyticsEvent"

Cohesion: 0.12
Nodes (9): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule, TrackingPort,
AnalyticsEvent, CatalogRefreshed, CatalogViewed, FavoriteToggled (+1 more)

### Community 265 - "TrackListItemUi"

Cohesion: 0.28
Nodes (4): TracksFilter, All, Favorites, TrackListPresenterMapper

### Community 269 - "AlbumsTheme"

Cohesion: 0.15
Nodes (5): TrackIdChip (), TrackIdChipPreview (), CustomChip (), CustomChipPreview (), AlbumsTheme
()

### Community 270 - "AlbumFilter"

Cohesion: 0.40
Nodes (3): AlbumFilter, All, Favorites

## Knowledge Gaps

- **12 isolated node (s):** `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled`, `TrackSelected`,
  `All` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 370 node (s) total have
  ≤1 connection when file, concept and rationale nodes are included.)
- **263 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated
  nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `ObserveTrackUseCase`, `TrackRepositoryPort.kt`,
  `TrackListItemUi`, `ResourceStateTest.kt`, `TrackListViewModelTest.kt`, `TrackLocalMapper`,
  `TrackRepositoryAdapter`, `TrackRemoteDataSourceImplTest.kt`, `SetTrackFavoriteUseCase`,
  `TrackDetailUi`, `TrackServiceImpl`, `TrackRepositoryAdapterTest.kt`, `TrackLocalDataSourceImpl`,
  `TrackLocalDataSourceImplTest.kt`, `TrackRepositoryPort`, `TrackLocalDataSource`,
  `TrackRepositoryAdapter.kt`, `TrackUseCasesTest.kt`, `TrackRemoteDataSource`?**
  _High betweenness centrality (0.195) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled` to the rest of the system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `TrackDetailViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.1341991341991342 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `NavigationHost.kt` to `TrackListViewModel.kt`,
  `FavoriteTracksViewModel.kt`, `AlbumLocalDataSourceImplTest.kt`, `TrackListViewModelTest.kt`?**
  _High betweenness centrality (0.053) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `AlbumsTheme()` (e.g. with `.onCreate()` and
  `TrackThumbnailPreview()`) actually correct?**
  _`AlbumsTheme()` has 2 INFERRED edges - model-reasoned connections that need verification._
- **Should `TrackListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.11231884057971014 - nodes in this community are weakly interconnected._