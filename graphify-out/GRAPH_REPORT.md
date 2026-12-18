# Graph Report - migrated  (2026-12-18)

## Corpus Check
- 100 files · ~24,174 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file(s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 160 files seen (28%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 1007 nodes · 1733 edges · 258 communities (16 shown, 242 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 45 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `6ec21629`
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
- TrackListUiState
- TrackDetailHeader.kt
- ErrorContent.kt
- TrackListScreen.kt
- CatalogMetadataDao
- TrackListRow.kt
- TrackDetailScreen.kt
- AlbumFilter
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
- FavoriteTracksViewModel.kt
- TrackDetailUiState
- SetTrackFavoriteUseCase
- KoinApplication

## God Nodes (most connected - your core abstractions)
1. `Track` - 71 edges
2. `TrackListViewModel` - 24 edges
3. `AnalyticsEvent` - 24 edges
4. `Navigator` - 18 edges
5. `TrackServiceImpl` - 18 edges
6. `AlbumsTheme()` - 18 edges
7. `TrackDao` - 17 edges
8. `SetTrackFavoriteUseCase` - 16 edges
9. `TrackEntity` - 15 edges
10. `FavoriteTracksViewModel` - 15 edges

## Surprising Connections (you probably didn't know these)
- `NavigationHost()` --calls--> `EmptyContent()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt
- `TrackDetailViewModel` --references--> `SetTrackFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetTrackFavoriteUseCase.kt
- `FavoriteTracksViewModel` --references--> `SetTrackFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/favorites/FavoriteTracksViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetTrackFavoriteUseCase.kt
- `TrackListViewModel` --references--> `RefreshTracksUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshTracksUseCase.kt
- `TrackListViewModel` --references--> `SetTrackFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetTrackFavoriteUseCase.kt

## Import Cycles
- None detected.

## Communities (258 total, 242 thin omitted)

### Community 1 - "TrackListViewModel.kt"
Cohesion: 0.12
Nodes (3): TrackListViewModel, FavoriteUpdateFailed, TrackListEffect

### Community 9 - "TrackListViewModelTest.kt"
Cohesion: 0.05
Nodes (11): FakeTrackingPort, FakeTrackRepository, TrackUseCasesTest, TrackRepositoryPort, TrackServiceImpl, TrackingPort, TrackingServiceImpl, FakeAlbumRepository (+3 more)

### Community 15 - "Track"
Cohesion: 0.06
Nodes (11): ResourceStateTest, Track, TrackTest, TrackLocalDataSource, TrackRemoteDataSource, TrackDataSource, TrackRepositoryAdapter, FakeTrackLocalDataSource (+3 more)

### Community 16 - "TrackRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (6): TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto, TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient()

### Community 17 - "AnalyticsEvent"
Cohesion: 0.06
Nodes (13): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule, ObserveTracksUseCase, ObserveTrackUseCase, RefreshTracksUseCase, TrackServicePort, TrackingServicePort (+5 more)

### Community 31 - "TrackDetailContent.kt"
Cohesion: 0.20
Nodes (3): TrackDetailContent(), TrackDetailContentPreview(), TrackDetailEventHandler

### Community 55 - ".createViewModel"
Cohesion: 0.14
Nodes (4): FakeAlbumRepository, FakeNavigator, FakeTrackingPort, TrackListViewModelTest

### Community 65 - "AlbumChip.kt"
Cohesion: 0.25
Nodes (4): AlbumChip(), AlbumChipPreview(), TrackIdChip(), TrackIdChipPreview()

### Community 66 - "AlbumsTheme"
Cohesion: 0.18
Nodes (3): EmptyContent(), EmptyContentPreview(), AlbumsTheme()

### Community 67 - "TrackListContent.kt"
Cohesion: 0.08
Nodes (11): AlbumFilterChips(), AppendLoadingItem(), StaleBanner(), TrackList(), TrackListRowEventHandler, TrackListBody(), TrackListContent(), TrackListContentPreview() (+3 more)

### Community 78 - "TrackListUiState"
Cohesion: 0.20
Nodes (10): Error, Idle, Loading, Refreshing, Stale, TrackListError, CatalogRefreshFailed, FavoriteUpdateFailed (+2 more)

### Community 79 - "TrackDetailHeader.kt"
Cohesion: 0.14
Nodes (6): TrackThumbnail(), TrackThumbnailPreview(), TrackThumbnailUi, TrackDetailUi, TrackDetailHeader(), TrackDetailHeaderPreview()

### Community 81 - "ErrorContent.kt"
Cohesion: 0.38
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

### Community 85 - "TrackListRow.kt"
Cohesion: 0.16
Nodes (6): TrackListItemUi, TrackListRow(), TrackListRowEventHandler, TrackListRowPreview(), TrackListRowEventHandler, TrackRowBody()

### Community 97 - "AlbumFilter"
Cohesion: 0.18
Nodes (7): TracksFilter, All, Favorites, TrackListPresenterMapper, AlbumFilter, All, Favorites

### Community 254 - "TrackDetailUiState"
Cohesion: 0.27
Nodes (8): Content, Error, Loading, NotFound, TrackDetailError, FavoriteUpdateFailed, LoadFailed, TrackDetailUiState

## Knowledge Gaps
- **12 isolated node(s):** `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled`, `TrackSelected`, `FavoriteUpdateFailed` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 357 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **242 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `AlbumFilter`, `TrackLocalDataSourceImplTest.kt`, `TrackListViewModelTest.kt`, `TrackLocalDataSourceImpl`, `TrackEntity`, `TrackRemoteDataSourceImplTest.kt`, `AnalyticsEvent`, `.createViewModel`?**
  _High betweenness centrality (0.168) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled` to the rest of the system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `TrackListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.12318840579710146 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `Navigator` to `TrackListViewModel.kt`, `NavigatorImpl.kt`, `TrackListViewModelTest.kt`, `NavigationModule.kt`, `NavigationHost.kt`, `.createViewModel`, `FavoriteTracksViewModel.kt`?**
  _High betweenness centrality (0.071) - this node is a cross-community bridge._
- **Should `TrackListViewModelTest.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.05078855920876771 - nodes in this community are weakly interconnected._
- **Why does `TrackListItemUi` connect `TrackListRow.kt` to `AlbumFilter`, `TrackListContent.kt`, `TrackListUiState`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._