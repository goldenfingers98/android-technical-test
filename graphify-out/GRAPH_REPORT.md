# Graph Report - migrated  (2026-12-18)

## Corpus Check
- 100 files · ~24,174 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file(s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 160 files seen (28%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 1007 nodes · 1733 edges · 254 communities (14 shown, 240 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 45 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `dadb9321`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- TrackDetailViewModel.kt
- TrackListViewModel.kt
- MainActivity.kt
- TrackListViewModelTest.kt
- Track
- TrackRemoteDataSourceImplTest.kt
- AnalyticsEvent
- AlbumsPresenterModule
- TrackDetailContent.kt
- AlbumsDomainModule.kt
- AlbumsDataModule.kt
- AlbumLocalDataSourceImplTest.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt
- NavigationHost.kt
- AlbumsDatabase
- .createViewModel
- TrackDao
- AlbumChip.kt
- AlbumsTheme
- TrackListContent.kt
- FavoriteHeart.kt
- TrackLocalDataSourceImpl
- TrackIdChip.kt
- TrackDetailHeader.kt
- ErrorContent.kt
- TrackListScreen.kt
- CatalogMetadataDao
- TrackListRow.kt
- TrackDetailScreen.kt
- TrackDetailUi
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

## God Nodes (most connected - your core abstractions)
1. `Track` - 71 edges
2. `AnalyticsEvent` - 24 edges
3. `TrackListViewModel` - 24 edges
4. `TrackServiceImpl` - 18 edges
5. `Navigator` - 18 edges
6. `AlbumsTheme()` - 18 edges
7. `TrackDao` - 17 edges
8. `SetTrackFavoriteUseCase` - 16 edges
9. `TrackServicePort` - 15 edges
10. `TrackRepositoryPort` - 15 edges

## Surprising Connections (you probably didn't know these)
- `NavigationHost()` --calls--> `EmptyContent()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt
- `NavigationHost()` --calls--> `TrackDetailScreen()`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailScreen.kt
- `NavigationHost()` --calls--> `FavoriteTracksScreen()`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/favorites/FavoriteTracksScreen.kt
- `NavigationHost()` --calls--> `TrackListScreen()`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListScreen.kt
- `NavigationHost()` --references--> `Navigator`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/navigation/Navigator.kt

## Import Cycles
- None detected.

## Communities (254 total, 240 thin omitted)

### Community 0 - "TrackDetailViewModel.kt"
Cohesion: 0.10
Nodes (10): ResourceStateTest, TrackDetailViewModel, Content, Error, Loading, NotFound, TrackDetailError, FavoriteUpdateFailed (+2 more)

### Community 1 - "TrackListViewModel.kt"
Cohesion: 0.05
Nodes (21): TracksFilter, All, Favorites, FavoriteTracksViewModel, TrackListPresenterMapper, TrackListViewModel, FavoriteUpdateFailed, TrackListEffect (+13 more)

### Community 9 - "TrackListViewModelTest.kt"
Cohesion: 0.05
Nodes (11): FakeTrackingPort, FakeTrackRepository, TrackUseCasesTest, TrackRepositoryPort, TrackServiceImpl, TrackingPort, TrackingServiceImpl, FakeAlbumRepository (+3 more)

### Community 15 - "Track"
Cohesion: 0.07
Nodes (9): Track, TrackTest, TrackLocalDataSource, TrackRemoteDataSource, TrackDataSource, TrackRepositoryAdapter, FakeTrackLocalDataSource, FakeTrackRemoteDataSource (+1 more)

### Community 16 - "TrackRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (6): TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto, TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient()

### Community 17 - "AnalyticsEvent"
Cohesion: 0.05
Nodes (14): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule, ObserveTracksUseCase, ObserveTrackUseCase, RefreshTracksUseCase, SetTrackFavoriteUseCase, TrackServicePort (+6 more)

### Community 31 - "TrackDetailContent.kt"
Cohesion: 0.27
Nodes (3): TrackDetailContent(), TrackDetailContentPreview(), TrackDetailEventHandler

### Community 55 - ".createViewModel"
Cohesion: 0.14
Nodes (4): FakeAlbumRepository, FakeNavigator, FakeTrackingPort, TrackListViewModelTest

### Community 66 - "AlbumsTheme"
Cohesion: 0.18
Nodes (3): EmptyContent(), EmptyContentPreview(), AlbumsTheme()

### Community 67 - "TrackListContent.kt"
Cohesion: 0.08
Nodes (11): AlbumFilterChips(), AppendLoadingItem(), StaleBanner(), TrackList(), TrackListRowEventHandler, TrackListBody(), TrackListContent(), TrackListContentPreview() (+3 more)

### Community 79 - "TrackDetailHeader.kt"
Cohesion: 0.18
Nodes (3): TrackThumbnail(), TrackThumbnailPreview(), TrackThumbnailUi

### Community 81 - "ErrorContent.kt"
Cohesion: 0.38
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

### Community 85 - "TrackListRow.kt"
Cohesion: 0.13
Nodes (6): TrackListItemUi, TrackListRow(), TrackListRowEventHandler, TrackListRowPreview(), TrackListRowEventHandler, TrackRowBody()

### Community 97 - "TrackDetailUi"
Cohesion: 0.24
Nodes (4): TrackDetailPresenterMapper, TrackDetailUi, TrackDetailHeader(), TrackDetailHeaderPreview()

## Knowledge Gaps
- **12 isolated node(s):** `All`, `Favorites`, `CatalogViewed`, `CatalogRefreshed`, `TrackSelected` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 357 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **240 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `TrackDetailViewModel.kt`, `TrackDetailUi`, `TrackListViewModel.kt`, `TrackLocalDataSourceImplTest.kt`, `TrackListViewModelTest.kt`, `TrackLocalDataSourceImpl`, `TrackEntity`, `TrackRemoteDataSourceImplTest.kt`, `AnalyticsEvent`, `TrackListRow.kt`, `.createViewModel`?**
  _High betweenness centrality (0.194) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `All`, `Favorites`, `CatalogViewed` to the rest of the system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `TrackDetailViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.0960591133004926 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `Navigator` to `TrackListViewModel.kt`, `NavigatorImpl.kt`, `TrackListViewModelTest.kt`, `NavigationModule.kt`, `NavigationHost.kt`, `.createViewModel`?**
  _High betweenness centrality (0.053) - this node is a cross-community bridge._
- **Should `TrackListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.053939714436805924 - nodes in this community are weakly interconnected._
- **Why does `TrackListItemUi` connect `TrackListRow.kt` to `TrackListViewModel.kt`, `TrackListContent.kt`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._