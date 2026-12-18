# Graph Report - migrated  (2026-12-18)

## Corpus Check
- 100 files · ~24,195 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file(s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 160 files seen (28%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 1015 nodes · 1736 edges · 282 communities (19 shown, 263 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 52 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `79d448b2`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- TrackDetailViewModel.kt
- TrackListViewModel.kt
- MainActivity.kt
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
- TrackListEventHandler
- AlbumsDatabase
- .createViewModel
- TrackDao
- AlbumChip.kt
- TrackListContent.kt
- FavoriteHeart.kt
- TrackLocalDataSourceImpl
- TrackDetailHeader.kt
- ErrorContent.kt
- TrackListScreen.kt
- CatalogMetadataDao
- TrackListRow.kt
- TrackListUiState
- TrackDetailScreen.kt
- TrackLocalDataSourceImplTest.kt
- NavigatorImpl.kt
- TrackEntity
- FavoriteTracksScreen.kt
- TrackListEventHandler
- Navigator
- NavigationModule.kt
- TracksUseCaseModule.kt
- TrackingDomainModule.kt
- TrackDetailEventHandler
- TrackServiceImpl
- AnalyticsEvent
- TrackingModule.kt
- TrackListItemUi
- TrackRepositoryPort
- FavoriteTracksViewModel.kt
- AlbumsTheme
- TrackIdChip.kt
- EmptyContent.kt
- ObserveTrackUseCase
- MainDispatcherRule
- AlbumFilter

## God Nodes (most connected - your core abstractions)
1. `Track` - 71 edges
2. `AnalyticsEvent` - 24 edges
3. `TrackListViewModel` - 23 edges
4. `Navigator` - 18 edges
5. `AlbumFilter` - 17 edges
6. `TrackServiceImpl` - 17 edges
7. `TrackDao` - 17 edges
8. `AlbumsTheme()` - 17 edges
9. `SetTrackFavoriteUseCase` - 16 edges
10. `FavoriteTracksViewModel` - 15 edges

## Surprising Connections (you probably didn't know these)
- `NavigationHost()` --calls--> `TrackDetailScreen()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailScreen.kt
- `NavigationHost()` --calls--> `FavoriteTracksScreen()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/favorites/FavoriteTracksScreen.kt
- `NavigationHost()` --calls--> `EmptyContent()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt
- `NavigationHost()` --calls--> `TrackListScreen()`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListScreen.kt
- `NavigationHost()` --references--> `Navigator`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/navigation/Navigator.kt

## Import Cycles
- None detected.

## Communities (282 total, 263 thin omitted)

### Community 0 - "TrackDetailViewModel.kt"
Cohesion: 0.13
Nodes (9): TrackDetailViewModel, Content, Error, Loading, NotFound, TrackDetailError, FavoriteUpdateFailed, LoadFailed (+1 more)

### Community 1 - "TrackListViewModel.kt"
Cohesion: 0.10
Nodes (3): TrackListViewModel, FavoriteUpdateFailed, TrackListEffect

### Community 15 - "Track"
Cohesion: 0.06
Nodes (10): ResourceStateTest, Track, TrackLocalDataSource, TrackRemoteDataSource, TrackDataSource, TrackRepositoryAdapter, FakeTrackLocalDataSource, FakeTrackRemoteDataSource (+2 more)

### Community 16 - "TrackRemoteDataSourceImplTest.kt"
Cohesion: 0.06
Nodes (7): TrackTest, TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto, TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient()

### Community 17 - "SetTrackFavoriteUseCase"
Cohesion: 0.14
Nodes (5): ObserveTracksUseCase, RefreshTracksUseCase, SetTrackFavoriteUseCase, TrackServicePort, TrackingServicePort

### Community 31 - "TrackDetailContent.kt"
Cohesion: 0.24
Nodes (3): TrackDetailContent(), TrackDetailContentPreview(), TrackDetailEventHandler

### Community 36 - "AlbumLocalDataSourceImplTest.kt"
Cohesion: 0.10
Nodes (6): ConfigurationChangeTest, ExampleInstrumentedTest, FakeAlbumRepository, FakeNavigator, FakeTrackingPort, TrackListViewModelTest

### Community 55 - ".createViewModel"
Cohesion: 0.14
Nodes (3): FakeAlbumRepository, FakeTrackingPort, TrackDetailViewModelTest

### Community 67 - "TrackListContent.kt"
Cohesion: 0.15
Nodes (7): AlbumFilterChips(), AppendLoadingItem(), StaleBanner(), TrackList(), TrackListBody(), TrackListContent(), TrackListContentPreview()

### Community 79 - "TrackDetailHeader.kt"
Cohesion: 0.15
Nodes (6): TrackThumbnail(), TrackThumbnailPreview(), TrackThumbnailUi, TrackDetailUi, TrackDetailHeader(), TrackDetailHeaderPreview()

### Community 81 - "ErrorContent.kt"
Cohesion: 0.44
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

### Community 85 - "TrackListRow.kt"
Cohesion: 0.13
Nodes (5): TrackListRow(), TrackListRowEventHandler, TrackListRowPreview(), TrackListRowEventHandler, TrackRowBody()

### Community 94 - "TrackListUiState"
Cohesion: 0.20
Nodes (10): Error, Idle, Loading, Refreshing, Stale, TrackListError, CatalogRefreshFailed, FavoriteUpdateFailed (+2 more)

### Community 262 - "TrackServiceImpl"
Cohesion: 0.41
Nodes (5): FakeTrackingPort, FakeTrackRepository, TrackUseCasesTest, TrackServiceImpl, TrackingServiceImpl

### Community 263 - "AnalyticsEvent"
Cohesion: 0.18
Nodes (6): TrackingPort, AnalyticsEvent, CatalogRefreshed, CatalogViewed, FavoriteToggled, TrackSelected

### Community 264 - "TrackingModule.kt"
Cohesion: 0.24
Nodes (3): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule

### Community 265 - "TrackListItemUi"
Cohesion: 0.23
Nodes (5): TracksFilter, All, Favorites, TrackListPresenterMapper, TrackListItemUi

### Community 268 - "AlbumsTheme"
Cohesion: 0.46
Nodes (3): LoadingContent(), LoadingContentPreview(), AlbumsTheme()

### Community 274 - "AlbumFilter"
Cohesion: 0.40
Nodes (3): AlbumFilter, All, Favorites

## Knowledge Gaps
- **12 isolated node(s):** `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled`, `TrackSelected`, `FavoriteUpdateFailed` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 369 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **263 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `TrackLocalDataSourceImplTest.kt`, `TrackServiceImpl`, `TrackListViewModelTest.kt`, `TrackRepositoryPort`, `TrackLocalDataSourceImpl`, `TrackEntity`, `TrackListItemUi`, `ObserveTrackUseCase`, `TrackRemoteDataSourceImplTest.kt`, `SetTrackFavoriteUseCase`, `.observeTrack`, `.createViewModel`?**
  _High betweenness centrality (0.191) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled` to the rest of the system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `TrackDetailViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.1341991341991342 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `Navigator` to `TrackListViewModel.kt`, `AlbumLocalDataSourceImplTest.kt`, `NavigatorImpl.kt`, `TrackListViewModelTest.kt`, `FavoriteTracksViewModel.kt`, `NavigationModule.kt`, `NavigationHost.kt`?**
  _High betweenness centrality (0.050) - this node is a cross-community bridge._
- **Should `TrackListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.09971509971509972 - nodes in this community are weakly interconnected._
- **Why does `AlbumFilter` connect `AlbumFilter` to `TrackListViewModel.kt`, `TrackListContent.kt`, `AlbumLocalDataSourceImplTest.kt`, `TrackListItemUi`, `TrackListViewModelTest.kt`, `FavoriteTracksViewModel.kt`, `TrackListEventHandler`, `TrackListScreen.kt`, `TrackListEventHandler`, `TrackListUiState`?**
  _High betweenness centrality (0.038) - this node is a cross-community bridge._