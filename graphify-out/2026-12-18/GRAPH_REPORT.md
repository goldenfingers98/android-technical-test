# Graph Report - migrated  (2026-12-18)

## Corpus Check
- 100 files · ~24,197 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file(s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 160 files seen (28%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 1013 nodes · 1737 edges · 262 communities (15 shown, 247 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 52 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `a727712b`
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
- AlbumsDatabase
- FakeNavigator
- TrackDao
- AlbumChip.kt
- AlbumsTheme
- TrackListContent.kt
- FavoriteHeart.kt
- TrackLocalDataSourceImpl
- TrackDetailHeader.kt
- ErrorContent.kt
- TrackListScreen.kt
- CatalogMetadataDao
- TrackListRow.kt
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

## God Nodes (most connected - your core abstractions)
1. `Track` - 71 edges
2. `AnalyticsEvent` - 24 edges
3. `TrackListViewModel` - 23 edges
4. `Navigator` - 18 edges
5. `AlbumsTheme()` - 18 edges
6. `TrackDao` - 17 edges
7. `TrackServiceImpl` - 17 edges
8. `AlbumFilter` - 17 edges
9. `SetTrackFavoriteUseCase` - 16 edges
10. `TrackListViewModelTest` - 15 edges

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

## Communities (262 total, 247 thin omitted)

### Community 0 - "TrackDetailViewModel.kt"
Cohesion: 0.10
Nodes (11): TrackDetailPresenterMapper, TrackDetailViewModel, TrackDetailUi, Content, Error, Loading, NotFound, TrackDetailError (+3 more)

### Community 1 - "TrackListViewModel.kt"
Cohesion: 0.05
Nodes (21): TracksFilter, All, Favorites, FavoriteTracksViewModel, TrackListPresenterMapper, TrackListViewModel, FavoriteUpdateFailed, TrackListEffect (+13 more)

### Community 9 - "TrackListViewModelTest.kt"
Cohesion: 0.05
Nodes (6): TrackRepositoryPort, ResourceStateTest, FakeAlbumRepository, FakeTrackingPort, TrackDetailViewModelTest, MainDispatcherRule

### Community 15 - "Track"
Cohesion: 0.06
Nodes (9): Track, TrackTest, TrackLocalDataSource, TrackRemoteDataSource, TrackDataSource, TrackRepositoryAdapter, FakeTrackLocalDataSource, FakeTrackRemoteDataSource (+1 more)

### Community 16 - "TrackRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (6): TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto, TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient()

### Community 17 - "AnalyticsEvent"
Cohesion: 0.05
Nodes (20): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule, ObserveTracksUseCase, ObserveTrackUseCase, RefreshTracksUseCase, SetTrackFavoriteUseCase, FakeTrackingPort (+12 more)

### Community 31 - "TrackDetailContent.kt"
Cohesion: 0.27
Nodes (3): TrackDetailContent(), TrackDetailContentPreview(), TrackDetailEventHandler

### Community 36 - "AlbumLocalDataSourceImplTest.kt"
Cohesion: 0.12
Nodes (5): ConfigurationChangeTest, ExampleInstrumentedTest, FakeAlbumRepository, FakeTrackingPort, TrackListViewModelTest

### Community 65 - "AlbumChip.kt"
Cohesion: 0.26
Nodes (4): AlbumChip(), AlbumChipPreview(), TrackIdChip(), TrackIdChipPreview()

### Community 66 - "AlbumsTheme"
Cohesion: 0.17
Nodes (3): LoadingContent(), LoadingContentPreview(), AlbumsTheme()

### Community 67 - "TrackListContent.kt"
Cohesion: 0.15
Nodes (7): AlbumFilterChips(), AppendLoadingItem(), StaleBanner(), TrackList(), TrackListBody(), TrackListContent(), TrackListContentPreview()

### Community 79 - "TrackDetailHeader.kt"
Cohesion: 0.15
Nodes (5): TrackThumbnail(), TrackThumbnailPreview(), TrackThumbnailUi, TrackDetailHeader(), TrackDetailHeaderPreview()

### Community 81 - "ErrorContent.kt"
Cohesion: 0.44
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

### Community 82 - "TrackListScreen.kt"
Cohesion: 0.17
Nodes (3): TrackListScreen(), EmptyContent(), EmptyContentPreview()

### Community 85 - "TrackListRow.kt"
Cohesion: 0.12
Nodes (6): TrackListItemUi, TrackListRow(), TrackListRowEventHandler, TrackListRowPreview(), TrackListRowEventHandler, TrackRowBody()

## Knowledge Gaps
- **12 isolated node(s):** `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled`, `TrackSelected`, `FavoriteUpdateFailed` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 365 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **247 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `TrackDetailViewModel.kt`, `TrackListViewModel.kt`, `TrackLocalDataSourceImplTest.kt`, `TrackListViewModelTest.kt`, `TrackLocalDataSourceImpl`, `TrackEntity`, `TrackRemoteDataSourceImplTest.kt`, `AnalyticsEvent`, `TrackListRow.kt`?**
  _High betweenness centrality (0.186) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled` to the rest of the system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `TrackDetailViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.09885057471264368 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `Navigator` to `TrackListViewModel.kt`, `NavigatorImpl.kt`, `TrackListViewModelTest.kt`, `NavigationModule.kt`, `NavigationHost.kt`, `FakeNavigator`?**
  _High betweenness centrality (0.044) - this node is a cross-community bridge._
- **Are the 8 inferred relationships involving `AlbumsTheme()` (e.g. with `.onCreate()` and `AlbumChipPreview()`) actually correct?**
  _`AlbumsTheme()` has 8 INFERRED edges - model-reasoned connections that need verification._
- **Should `TrackListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.050595238095238096 - nodes in this community are weakly interconnected._