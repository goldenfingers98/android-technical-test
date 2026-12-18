# Graph Report - migrated  (2026-12-18)

## Corpus Check

- 100 files · ~29,050 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file(s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 160 files seen (28%) have no supported extractor and are missing from this graph
  entirely. It may look complete while representing only part of the codebase.

## Summary

- 1033 nodes · 1756 edges · 285 communities (20 shown, 265 thin omitted)
- Extraction: 99% EXTRACTED · 1% INFERRED · 0% AMBIGUOUS · INFERRED: 22 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness

- Built from commit: `3155a2fe`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- TrackDetailViewModel.kt
- TrackListViewModel.kt
- MainActivity.kt
- .createViewModel
- Track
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
- AlbumsDatabase
- AlbumChip.kt
- TrackServiceImpl
- TrackListContent.kt
- FavoriteHeart.kt
- ConfigurationChangeTest.kt
- TrackDetailUiState
- TrackDetailHeader.kt
- ErrorContent.kt
- TrackLocalDataSourceImpl
- TrackListRow.kt
- TrackListUiState
- TrackListScreen.kt
- CatalogMetadataDao
- TrackListEventHandler
- TrackLocalDataSourceImplTest.kt
- TrackTest.kt
- TrackListEventHandler
- LoadingContent.kt
- TracksUseCaseModule.kt
- EmptyContent.kt
- TrackingDomainModule.kt
- TrackDetailEventHandler
- ResourceState
- AnalyticsEvent
- TrackListItemUi
- FavoriteTracksViewModel.kt
- TrackLocalMapper
- AlbumsTheme

## God Nodes (most connected - your core abstractions)
1. `Track` - 71 edges
2. `AlbumsTheme()` - 28 edges
3. `ResourceState` - 24 edges
4. `AnalyticsEvent` - 24 edges
5. `TrackListViewModel` - 23 edges
6. `TrackServiceImpl` - 18 edges
7. `Navigator` - 18 edges
8. `TrackDao` - 17 edges
9. `AlbumFilter` - 17 edges
10. `SetTrackFavoriteUseCase` - 16 edges

## Surprising Connections (you probably didn't know these)
- `NavigationHost()` --calls--> `TrackListScreen()`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListScreen.kt
- `NavigationHost()` --calls--> `EmptyContent()`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt →
  presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt
- `NavigatorImpl` --calls--> `TrackListDestination`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigatorImpl.kt →
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListScreen.kt
- `ObserveTrackUseCase` --references--> `TrackServicePort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/ObserveTrackUseCase.kt →
  domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/api/TrackServicePort.kt
- `ObserveTrackUseCase` --references--> `TrackingServicePort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/ObserveTrackUseCase.kt →
  domain/tracking/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/tracking/ports/api/TrackingServicePort.kt

## Import Cycles
- None detected.

## Communities (285 total, 265 thin omitted)

### Community 1 - "TrackListViewModel.kt"

Cohesion: 0.11
Nodes (3): TrackListViewModel, FavoriteUpdateFailed, TrackListEffect

### Community 9 - ".createViewModel"

Cohesion: 0.21
Nodes (3): FakeAlbumRepository, FakeTrackingPort, TrackDetailViewModelTest

### Community 15 - "Track"

Cohesion: 0.07
Nodes (10): TrackRepositoryPort, ResourceStateTest, Track, TrackLocalDataSource,
TrackRemoteDataSource, TrackDataSource, TrackRepositoryAdapter, FakeTrackLocalDataSource (+2 more)

### Community 16 - "TrackRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (6): TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto,
TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient ()

### Community 17 - "SetTrackFavoriteUseCase"

Cohesion: 0.12
Nodes (5): ObserveTracksUseCase, RefreshTracksUseCase, SetTrackFavoriteUseCase, TrackServicePort,
TrackingServicePort

### Community 31 - "TrackDetailContent.kt"

Cohesion: 0.22
Nodes (3): TrackDetailContent(), TrackDetailContentPreview(), TrackDetailEventHandler

### Community 36 - "AlbumLocalDataSourceImplTest.kt"

Cohesion: 0.13
Nodes (5): FakeAlbumRepository, FakeNavigator, FakeTrackingPort, MainDispatcherRule,
TrackListViewModelTest

### Community 52 - "NavigationHost.kt"

Cohesion: 0.05
Nodes (8): NavigationHost (), NavigationModule, NavigatorImpl, TrackDetailDestination,
TrackDetailScreen (), FavoriteTracksDestination, FavoriteTracksScreen (), Navigator

### Community 54 - "TrackDetailUi"
Cohesion: 0.24
Nodes (4): TrackDetailPresenterMapper, TrackDetailUi, TrackDetailHeader (), TrackDetailHeaderPreview
()

### Community 66 - "TrackServiceImpl"

Cohesion: 0.30
Nodes (5): FakeTrackingPort, FakeTrackRepository, TrackUseCasesTest, TrackServiceImpl,
TrackingServiceImpl

### Community 67 - "TrackListContent.kt"

Cohesion: 0.16
Nodes (7): AlbumFilterChips(), AppendLoadingItem(), StaleBanner(), TrackList(), TrackListBody(), TrackListContent(), TrackListContentPreview()

### Community 76 - "TrackDetailUiState"

Cohesion: 0.27
Nodes (8): Content, Error, Loading, NotFound, TrackDetailError, FavoriteUpdateFailed, LoadFailed,
TrackDetailUiState

### Community 79 - "TrackDetailHeader.kt"
Cohesion: 0.19
Nodes (3): TrackThumbnail (), TrackThumbnailPreview (), TrackThumbnailUi

### Community 81 - "ErrorContent.kt"

Cohesion: 0.33
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

### Community 85 - "TrackListRow.kt"

Cohesion: 0.13
Nodes (7): TrackListItemUi, TrackChips (), TrackListRow (), TrackListRowEventHandler,
TrackListRowPreview (), TrackListRowEventHandler, TrackRowBody ()

### Community 94 - "TrackListUiState"
Cohesion: 0.20
Nodes (10): Error, Idle, Loading, Refreshing, Stale, TrackListError, CatalogRefreshFailed, FavoriteUpdateFailed (+2 more)

### Community 262 - "ResourceState"

Cohesion: 0.16
Nodes (6): ObserveTrackUseCase, Error, Loading, NotFound, ResourceState, Success

### Community 264 - "AnalyticsEvent"

Cohesion: 0.11
Nodes (9): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule, TrackingPort,
AnalyticsEvent, CatalogRefreshed, CatalogViewed, FavoriteToggled (+1 more)

### Community 265 - "TrackListItemUi"

Cohesion: 0.18
Nodes (7): TracksFilter, All, Favorites, TrackListPresenterMapper, AlbumFilter, All, Favorites

### Community 269 - "AlbumsTheme"

Cohesion: 0.16
Nodes (5): TrackIdChip (), TrackIdChipPreview (), CustomChip (), CustomChipPreview (), AlbumsTheme
()

## Knowledge Gaps

- **13 isolated node (s):** `All`, `Favorites`, `Success`, `CatalogViewed`, `CatalogRefreshed` (+8
  more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 384 node (s) total have
  ≤1 connection when file, concept and rationale nodes are included.)
- **265 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated
  nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `TrackServiceImpl`, `TrackLocalDataSourceImplTest.kt`,
  `ResourceState`, `TrackServiceImpl.kt`, `TrackTest.kt`, `TrackListItemUi`, `.createViewModel`,
  `TrackLocalMapper`, `.observeTrack`, `TrackRemoteDataSourceImplTest.kt`,
  `SetTrackFavoriteUseCase`, `TrackListViewModelTest.kt`, `TrackLocalDataSourceImpl`,
  `TrackDetailUi`?**
  _High betweenness centrality (0.172) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `All`, `Favorites`, `Success` to the rest of the system?**
  _13 weakly-connected nodes found - possible missing edges._
- **Should `TrackListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.1076923076923077 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `NavigationHost.kt` to `TrackListViewModel.kt`,
  `TrackListViewModelTest.kt`, `FavoriteTracksViewModel.kt`, `AlbumLocalDataSourceImplTest.kt`?**
  _High betweenness centrality (0.049) - this node is a cross-community bridge._
- **Should `Track` be split into smaller, more focused modules?**
  _Cohesion score 0.06558118498417007 - nodes in this community are weakly interconnected._
- **Why does `AlbumFilter` connect `TrackListItemUi` to `TrackListViewModel.kt`,
  `TrackListEventHandler`, `TrackListContent.kt`, `AlbumLocalDataSourceImplTest.kt`,
  `FavoriteTracksViewModel.kt`, `TrackListEventHandler`, `TrackListViewModelTest.kt`,
  `TrackListUiState`, `TrackListScreen.kt`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._