# Graph Report - migrated  (2026-12-19)

## Corpus Check

- 103 files · ~31,061 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file(s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 163 files seen (27%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary

- 927 nodes · 2044 edges · 110 communities (23 shown, 87 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 75 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness

- Built from commit: `6b23c5fc`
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
- NavigatorImpl.kt
- TrackServiceImpl
- FakeAlbumRepository
- AlbumFilter
- TrackDetailScreen.kt
- TrackDetailContent.kt
- AlbumsTheme
- AnalyticsEvent
- FakeTrackRepository
- AlbumChip.kt
- FavoriteTracksViewModel.kt
- TrackListViewModelTest.kt
- ComponentScan
- FavoriteHeart.kt
- AnalyticsEvent
- TrackDetailUiState
- TrackingPort
- TrackListPresenterMapper
- ExperimentalCoroutinesApi
- Navigator
- NavigationModule.kt
- TrackDetailUi
- TrackListEventHandler
- EmptyContent.kt
- FavoriteTracksScreen.kt
- AlbumsDomainModule.kt
- TrackingDomainModule.kt
- AlbumsDataModule.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumsPresenterModule.kt
- ResourceState
- Track
- TrackDetailEventHandler
- TrackListEventHandler
- MainDispatcherRule
- LoadingContent.kt
- TrackingServiceImplTest.kt
- TrackIdChip.kt
- TrackTest.kt
- TrackRepositoryPort.kt

## God Nodes (most connected - your core abstractions)
1. `Track` - 87 edges
2. `AnalyticsEvent` - 32 edges
3. `TrackServiceImpl` - 31 edges
4. `ResourceState` - 27 edges
5. `TrackListViewModel` - 23 edges
6. `TrackRepositoryAdapter` - 21 edges
7. `TrackingServiceImpl` - 21 edges
8. `FakeTrackLocalDataSource` - 20 edges
9. `TrackRepositoryPort` - 20 edges
10. `SetTrackFavoriteUseCase` - 20 edges

## Surprising Connections (you probably didn't know these)
- `NavigationHost()` --calls--> `FavoriteTracksScreen()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt →
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/favorites/FavoriteTracksScreen.kt
- `NavigationHost()` --calls--> `TrackDetailScreen()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt →
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailScreen.kt
- `NavigationHost()` --calls--> `EmptyContent()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt
- `FavoriteTracksViewModel` --references--> `SetTrackFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/favorites/FavoriteTracksViewModel.kt →
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetTrackFavoriteUseCase.kt
- `FakeTrackRepository` --implements--> `TrackRepositoryPort`  [EXTRACTED]
  presentation/albums/presenter/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/favorites/FavoriteTracksViewModelTest.kt →
  domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/TrackRepositoryPort.kt

## Import Cycles
- None detected.

## Communities (110 total, 87 thin omitted)

### Community 0 - "TrackDetailHeader.kt"

Cohesion: 0.19
Nodes (3): TrackThumbnail (), TrackThumbnailPreview (), TrackThumbnailUi

### Community 1 - "TrackRepositoryAdapter"

Cohesion: 0.09
Nodes (7): TrackLocalDataSource, TrackRemoteDataSource, TrackDataSource, TrackRepositoryAdapter,
FakeTrackLocalDataSource, FakeTrackRemoteDataSource, TrackRepositoryAdapterTest

### Community 3 - "TrackRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (6): TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto,
TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient ()

### Community 4 - "TrackListRow.kt"
Cohesion: 0.13
Nodes (7): TrackListItemUi, TrackChips (), TrackListRow (), TrackListRowEventHandler,
TrackListRowPreview (), TrackListRowEventHandler, TrackRowBody ()

### Community 5 - "TrackListContent.kt"
Cohesion: 0.16
Nodes (7): AppendLoadingItem (), StaleBanner (), TrackList (), TrackListBody (), TrackListContent
(), TrackListContentPreview (), TrackListFilterChips ()

### Community 6 - "TrackLocalDataSourceImplTest.kt"

Cohesion: 0.05
Nodes (8): AlbumsLocalModule, TrackLocalDataSourceImpl, AlbumsDatabase, CatalogMetadataDao,
TrackDao, CatalogMetadataEntity, TrackLocalDataSourceImplTest, ContextWrapper

### Community 9 - ".createViewModel"

Cohesion: 0.15
Nodes (4): FakeNavigator, FakeTrackingPort, FakeTrackRepository, TrackListViewModelTest

### Community 11 - "TrackServiceImpl"

Cohesion: 0.10
Nodes (11): SetTrackFavoriteUseCase, FakeTrackingPort, FakeTrackRepository, ThrowingTrackingPort,
TrackUseCasesTest, TrackServiceImpl, TrackingServiceImpl, FakeNavigator (+3 more)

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
Cohesion: 0.19
Nodes (3): CustomChip(), CustomChipPreview(), AlbumsTheme()

### Community 20 - "FavoriteTracksViewModel.kt"

Cohesion: 0.15
Nodes (3): FavoriteTracksViewModel, FavoriteUpdateFailed, TrackListEffect

### Community 25 - "AnalyticsEvent"

Cohesion: 0.15
Nodes (6): AnalyticsEvent, CatalogRefreshed, CatalogViewed, FavoriteCatalogViewed, FavoriteToggled,
TrackSelected

### Community 26 - "TrackDetailUiState"

Cohesion: 0.27
Nodes (8): Content, Error, Loading, NotFound, TrackDetailError, FavoriteUpdateFailed, LoadFailed,
TrackDetailUiState

### Community 27 - "TrackingPort"

Cohesion: 0.19
Nodes (4): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule, TrackingPort

### Community 29 - "ExperimentalCoroutinesApi"

Cohesion: 0.33
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

### Community 36 - "TrackDetailUi"

Cohesion: 0.24
Nodes (4): TrackDetailPresenterMapper, TrackDetailUi, TrackDetailHeader (), TrackDetailHeaderPreview
()

### Community 38 - "TrackListEventHandler"

Cohesion: 0.17
Nodes (4): TrackListEventHandler, TrackListFilter, All, Favorites

### Community 40 - "FavoriteTracksScreen.kt"

Cohesion: 0.15
Nodes (4): FavoriteTracksDestination, FavoriteTracksScreen (), TrackListDestination, TrackListScreen
()

### Community 53 - "ResourceState"

Cohesion: 0.16
Nodes (5): Error, Loading, NotFound, ResourceState, Success

### Community 55 - "Track"

Cohesion: 0.06
Nodes (10): ObserveFavoriteTracksUseCase, ObserveTracksUseCase, ObserveTrackUseCase,
RefreshTracksUseCase, TrackServicePort, ResourceStateTest, Track, TrackingServicePort (+2 more)

### Community 94 - "TrackingServiceImplTest.kt"

Cohesion: 0.31
Nodes (3): CapturingTrackingPort, ThrowingTrackingPort, TrackingServiceImplTest

## Knowledge Gaps

- **12 isolated node (s):** `CatalogRefreshed`, `CatalogViewed`, `FavoriteCatalogViewed`,
  `FavoriteToggled`, `TrackSelected` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 204 node (s) total have
  ≤1 connection when file, concept and rationale nodes are included.)
- **87 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated
  nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `TrackRepositoryAdapter`,
  `TrackRemoteDataSourceImplTest.kt`, `TrackDetailUi`, `TrackTest.kt`,
  `TrackLocalDataSourceImplTest.kt`, `TrackRepositoryPort.kt`, `.createViewModel`,
  `TrackServiceImpl`, `FakeAlbumRepository`, `FakeTrackRepository`, `ResourceState`,
  `TrackListViewModelTest.kt`, `TrackListPresenterMapper`?**
  _High betweenness centrality (0.257) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CatalogRefreshed`, `CatalogViewed`, `FavoriteCatalogViewed` to the rest of the
  system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `TrackRepositoryAdapter` be split into smaller, more focused modules?**
  _Cohesion score 0.09014675052410902 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `Navigator` to `NavigationHost.kt`, `NavigationModule.kt`,
  `TrackListViewModel.kt`, `.createViewModel`, `NavigatorImpl.kt`, `TrackServiceImpl`,
  `FavoriteTracksViewModel.kt`, `TrackListViewModelTest.kt`?**
  _High betweenness centrality (0.079) - this node is a cross-community bridge._
- **Are the 10 inferred relationships involving `TrackServiceImpl` (e.g. with `.`
  ObserveFavoriteTracksUseCase delegates to favorites and tracks FavoriteCatalogViewed`()` and `.`
  ObserveTracksUseCase delegates to all tracks and tracks CatalogViewed`()`) actually correct?**
  _`TrackServiceImpl` has 10 INFERRED edges - model-reasoned connections that need verification._
- **Should `NavigationHost.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.12418300653594772 - nodes in this community are weakly interconnected._