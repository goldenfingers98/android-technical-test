# Graph Report - migrated  (2026-12-19)

## Corpus Check

- 100 files · ~30,302 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file(s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 160 files seen (28%) have no supported extractor and are missing from this graph
  entirely. It may look complete while representing only part of the codebase.

## Summary

- 904 nodes · 1875 edges · 125 communities (15 shown, 110 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 71 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness

- Built from commit: `1a9275b3`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- TrackDetailHeader.kt
- TrackRepositoryAdapter
- NavigationHost.kt
- TrackRemoteDataSourceImplTest.kt
- TrackListRow.kt
- TrackListContent.kt
- TrackDao
- TrackListViewModel.kt
- TrackDetailViewModel.kt
- .createViewModel
- NavigatorImpl.kt
- AnalyticsEvent
- FakeAlbumRepository
- AlbumsDatabase
- TrackDetailScreen.kt
- TrackDetailContent.kt
- AlbumsTheme
- AnalyticsEvent
- TrackLocalDataSourceImpl.kt
- AlbumChip.kt
- ComponentScan
- FavoriteHeart.kt
- CatalogMetadataDao
- TrackLocalDataSourceImplTest
- TrackEntity
- ExperimentalCoroutinesApi
- Navigator
- NavigationModule.kt
- TrackDetailUi
- EmptyContent.kt
- TrackListScreen.kt
- AlbumsDomainModule.kt
- TrackingDomainModule.kt
- AlbumsDataModule.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumsPresenterModule.kt
- Track
- TrackDetailEventHandler
- TrackListEventHandler
- LoadingContent.kt
- TrackIdChip.kt
- TrackLocalDataSourceImplTest.kt

## God Nodes (most connected - your core abstractions)

1. `Track` - 83 edges
2. `AnalyticsEvent` - 30 edges
3. `TrackServiceImpl` - 27 edges
4. `ResourceState` - 25 edges
5. `TrackListViewModel` - 23 edges
6. `TrackRepositoryAdapter` - 21 edges
7. `FakeTrackLocalDataSource` - 20 edges
8. `AlbumsTheme()` - 20 edges
9. `TrackingServiceImpl` - 19 edges
10. `FakeTrackRepository` - 19 edges

## Surprising Connections (you probably didn't know these)
- `NavigationHost()` --calls--> `TrackDetailScreen()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt →
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailScreen.kt
- `NavigationHost()` --calls--> `TrackListScreen()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt →
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListScreen.kt
- `NavigationHost()` --calls--> `EmptyContent()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt
- `NavigationHost()` --references--> `Navigator`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt →
  presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/navigation/Navigator.kt
- `FakeTrackRepository` --implements--> `TrackRepositoryPort`  [EXTRACTED]
  presentation/albums/presenter/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailViewModelTest.kt →
  domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/TrackRepositoryPort.kt

## Import Cycles
- None detected.

## Communities (125 total, 110 thin omitted)

### Community 0 - "TrackDetailHeader.kt"
Cohesion: 0.19
Nodes (3): TrackThumbnail (), TrackThumbnailPreview (), TrackThumbnailUi

### Community 1 - "TrackRepositoryAdapter"

Cohesion: 0.08
Nodes (7): TrackLocalDataSource, TrackRemoteDataSource, TrackDataSource, TrackRepositoryAdapter,
FakeTrackLocalDataSource, FakeTrackRemoteDataSource, TrackRepositoryAdapterTest

### Community 3 - "TrackRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (6): TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto,
TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient ()

### Community 4 - "TrackListRow.kt"

Cohesion: 0.15
Nodes (7): TrackListItemUi, TrackChips (), TrackListRow (), TrackListRowEventHandler,
TrackListRowPreview (), TrackListRowEventHandler, TrackRowBody ()

### Community 5 - "TrackListContent.kt"
Cohesion: 0.13
Nodes (7): AppendLoadingItem (), StaleBanner (), TrackList (), TrackListBody (), TrackListContent
(), TrackListContentPreview (), TrackListFilterChips ()

### Community 7 - "TrackListViewModel.kt"

Cohesion: 0.06
Nodes (17): TrackListViewModel, FavoriteUpdateFailed, TrackListEffect, TrackListEventHandler, Error,
Idle, Loading, Refreshing (+9 more)

### Community 8 - "TrackDetailViewModel.kt"

Cohesion: 0.11
Nodes (9): TrackDetailViewModel, Content, Error, Loading, NotFound, TrackDetailError,
FavoriteUpdateFailed, LoadFailed (+1 more)

### Community 9 - ".createViewModel"

Cohesion: 0.11
Nodes (4): FakeNavigator, FakeTrackingPort, FakeTrackRepository, TrackListViewModelTest

### Community 11 - "AnalyticsEvent"

Cohesion: 0.06
Nodes (20): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule, FakeTrackingPort,
FakeTrackRepository, ThrowingTrackingPort, TrackUseCasesTest, TrackRepositoryPort (+12 more)

### Community 12 - "FakeAlbumRepository"

Cohesion: 0.12
Nodes (3): FakeTrackingPort, FakeTrackRepository, TrackDetailViewModelTest

### Community 15 - "TrackDetailContent.kt"
Cohesion: 0.24
Nodes (3): TrackDetailContent(), TrackDetailContentPreview(), TrackDetailEventHandler

### Community 16 - "AlbumsTheme"

Cohesion: 0.18
Nodes (3): CustomChip(), CustomChipPreview(), AlbumsTheme()

### Community 29 - "ExperimentalCoroutinesApi"

Cohesion: 0.38
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

### Community 36 - "TrackDetailUi"
Cohesion: 0.24
Nodes (4): TrackDetailPresenterMapper, TrackDetailUi, TrackDetailHeader (), TrackDetailHeaderPreview
()

### Community 55 - "Track"

Cohesion: 0.05
Nodes (17): ObserveFavoriteTracksUseCase, ObserveTracksUseCase, ObserveTrackUseCase,
RefreshTracksUseCase, SetTrackFavoriteUseCase, TrackServicePort, ResourceStateTest,
FakeTrackRepository (+9 more)

## Knowledge Gaps

- **12 isolated node (s):** `CatalogRefreshed`, `CatalogViewed`, `FavoriteCatalogViewed`,
  `FavoriteToggled`, `TrackSelected` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 230 node (s) total have
  ≤1 connection when file, concept and rationale nodes are included.)
- **110 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated
  nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `TrackRepositoryAdapter`,
  `TrackRemoteDataSourceImplTest.kt`, `TrackDetailUi`, `TrackLocalDataSourceImplTest.kt`,
  `.createViewModel`, `AnalyticsEvent`, `FakeAlbumRepository`, `TrackLocalDataSourceImpl.kt`,
  `TrackLocalDataSourceImplTest`, `TrackEntity`?**
  _High betweenness centrality (0.254) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CatalogRefreshed`, `CatalogViewed`, `FavoriteCatalogViewed` to the rest of the
  system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `TrackRepositoryAdapter` be split into smaller, more focused modules?**
  _Cohesion score 0.07966101694915254 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `Navigator` to `NavigationHost.kt`, `NavigationModule.kt`,
  `TrackListViewModel.kt`, `.createViewModel`, `NavigatorImpl.kt`?**
  _High betweenness centrality (0.069) - this node is a cross-community bridge._
- **Are the 10 inferred relationships involving `TrackServiceImpl` (e.g. with `.`
  ObserveFavoriteTracksUseCase delegates to favorites and tracks FavoriteCatalogViewed`()` and `.`
  ObserveTracksUseCase delegates to all tracks and tracks CatalogViewed`()`) actually correct?**
  _`TrackServiceImpl` has 10 INFERRED edges - model-reasoned connections that need verification._
- **Should `NavigationHost.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.12418300653594772 - nodes in this community are weakly interconnected._