# Graph Report - migrated  (2026-12-18)

## Corpus Check

- 99 files · ~24,143 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file(s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 159 files seen (28%) have no supported extractor and are missing from this graph
  entirely. It may look complete while representing only part of the codebase.

## Summary

- 1011 nodes · 1727 edges · 267 communities (19 shown, 248 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 52 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness

- Built from commit: `e3d67a43`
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
- TrackListEventHandler
- TrackDetailUi
- TrackDetailUiState
- SetTrackFavoriteUseCase
- AlbumChip.kt
- TrackListContent.kt
- FavoriteHeart.kt
- TrackDetailHeader.kt
- ErrorContent.kt
- TrackListScreen.kt
- TrackListRow.kt
- TrackListUiState
- TrackDao
- TrackListEventHandler
- TracksUseCaseModule.kt
- TrackingDomainModule.kt
- TrackDetailEventHandler
- Navigator
- TrackListItemUi
- FavoriteTracksViewModel.kt
- AlbumsTheme
- TrackIdChip.kt
- EmptyContent.kt

## God Nodes (most connected - your core abstractions)
1. `Track` - 71 edges
2. `AnalyticsEvent` - 24 edges
3. `TrackListViewModel` - 23 edges
4. `Navigator` - 18 edges
5. `TrackServiceImpl` - 17 edges
6. `AlbumFilter` - 17 edges
7. `TrackDao` - 17 edges
8. `AlbumsTheme()` - 17 edges
9. `SetTrackFavoriteUseCase` - 16 edges
10. `TrackEntity` - 15 edges

## Surprising Connections (you probably didn't know these)

- `NavigationHost()` --calls--> `EmptyContent()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt →
  presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt
- `NavigationHost()` --calls--> `TrackDetailScreen()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailScreen.kt
- `NavigationHost()` --calls--> `FavoriteTracksScreen()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/favorites/FavoriteTracksScreen.kt
- `NavigationHost()` --calls--> `TrackListScreen()`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListScreen.kt
- `NavigationHost()` --references--> `Navigator`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/navigation/Navigator.kt

## Import Cycles
- None detected.

## Communities (267 total, 248 thin omitted)

### Community 1 - "TrackListViewModel.kt"

Cohesion: 0.12
Nodes (3): TrackListViewModel, FavoriteUpdateFailed, TrackListEffect

### Community 9 - "TrackListViewModelTest.kt"
Cohesion: 0.06
Nodes (6): TrackTest, TrackingPort, FakeAlbumRepository, FakeTrackingPort, TrackDetailViewModelTest,
MainDispatcherRule

### Community 15 - "Track"

Cohesion: 0.05
Nodes (11): TrackRepositoryPort, ResourceStateTest, Track, TrackLocalDataSource,
TrackRemoteDataSource, TrackDataSource, TrackRepositoryAdapter, FakeTrackLocalDataSource (+3 more)

### Community 16 - "TrackRemoteDataSourceImplTest.kt"

Cohesion: 0.07
Nodes (6): TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto,
TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient ()

### Community 17 - "AnalyticsEvent"
Cohesion: 0.06
Nodes (15): ObserveTracksUseCase, ObserveTrackUseCase, RefreshTracksUseCase, FakeTrackingPort,
FakeTrackRepository, TrackUseCasesTest, TrackServicePort, TrackServiceImpl (+7 more)

### Community 31 - "TrackDetailContent.kt"

Cohesion: 0.27
Nodes (3): TrackDetailContent(), TrackDetailContentPreview(), TrackDetailEventHandler

### Community 36 - "AlbumLocalDataSourceImplTest.kt"

Cohesion: 0.12
Nodes (5): ConfigurationChangeTest, FakeAlbumRepository, FakeNavigator, FakeTrackingPort,
TrackListViewModelTest

### Community 52 - "NavigationHost.kt"

Cohesion: 0.08
Nodes (5): NavigationHost (), TrackDetailDestination, TrackDetailScreen (),
FavoriteTracksDestination, FavoriteTracksScreen ()

### Community 54 - "TrackDetailUi"

Cohesion: 0.24
Nodes (4): TrackDetailPresenterMapper, TrackDetailUi, TrackDetailHeader (), TrackDetailHeaderPreview
()

### Community 55 - "TrackDetailUiState"

Cohesion: 0.27
Nodes (8): Content, Error, Loading, NotFound, TrackDetailError, FavoriteUpdateFailed, LoadFailed,
TrackDetailUiState

### Community 67 - "TrackListContent.kt"
Cohesion: 0.15
Nodes (7): AlbumFilterChips(), AppendLoadingItem(), StaleBanner(), TrackList(), TrackListBody(), TrackListContent(), TrackListContentPreview()

### Community 79 - "TrackDetailHeader.kt"

Cohesion: 0.19
Nodes (3): TrackThumbnail (), TrackThumbnailPreview (), TrackThumbnailUi

### Community 81 - "ErrorContent.kt"
Cohesion: 0.44
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

### Community 85 - "TrackListRow.kt"

Cohesion: 0.16
Nodes (4): TrackListItemUi, TrackListRow (), TrackListRowPreview (), TrackRowBody ()

### Community 94 - "TrackListUiState"
Cohesion: 0.20
Nodes (10): Error, Idle, Loading, Refreshing, Stale, TrackListError, CatalogRefreshFailed, FavoriteUpdateFailed (+2 more)

### Community 99 - "TrackDao"

Cohesion: 0.05
Nodes (9): AlbumsLocalModule, AlbumsDatabase, CatalogMetadataDao, TrackDao, CatalogMetadataEntity,
TrackEntity, TrackLocalMapper, TrackLocalDataSourceImplTest (+1 more)

### Community 264 - "Navigator"

Cohesion: 0.07
Nodes (8): NavigationModule, NavigatorImpl, DebugLoggingTrackingAdapter, NoOpTrackingAdapter,
TrackingModule, TrackListRowEventHandler, TrackListRowEventHandler, Navigator

### Community 265 - "TrackListItemUi"

Cohesion: 0.19
Nodes (7): TracksFilter, All, Favorites, TrackListPresenterMapper, AlbumFilter, All, Favorites

### Community 268 - "AlbumsTheme"
Cohesion: 0.46
Nodes (3): LoadingContent(), LoadingContentPreview(), AlbumsTheme()

## Knowledge Gaps
- **12 isolated node(s):** `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled`, `TrackSelected`, `FavoriteUpdateFailed` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 369 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **248 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated
  nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `TrackDao`, `TrackListViewModelTest.kt`, `TrackListItemUi`,
  `TrackRemoteDataSourceImplTest.kt`, `AnalyticsEvent`, `TrackListRow.kt`, `TrackDetailUi`?**
  _High betweenness centrality (0.179) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled` to the rest of the system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `TrackListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.11594202898550725 - nodes in this community are weakly interconnected._
- **Why does `AlbumFilter` connect `TrackListItemUi` to `TrackListViewModel.kt`,
  `TrackListContent.kt`, `AlbumLocalDataSourceImplTest.kt`, `TrackListViewModelTest.kt`,
  `FavoriteTracksViewModel.kt`, `TrackListEventHandler`, `TrackListScreen.kt`,
  `TrackListEventHandler`, `TrackListUiState`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._
- **Should `TrackListViewModelTest.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.056535504296698326 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `Navigator` to `TrackListViewModel.kt`,
  `AlbumLocalDataSourceImplTest.kt`, `TrackListViewModelTest.kt`, `FavoriteTracksViewModel.kt`,
  `NavigationHost.kt`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._