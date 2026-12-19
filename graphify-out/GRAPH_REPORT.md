# Graph Report - migrated  (2026-12-19)

## Corpus Check

- 103 files · ~30,879 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file(s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 163 files seen (27%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary

- 915 nodes · 2013 edges · 99 communities (21 shown, 78 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 69 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness

- Built from commit: `90d64a09`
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
- AlbumChip.kt
- FavoriteTracksViewModel.kt
- TrackListViewModelTest.kt
- ComponentScan
- FavoriteTracksScreen.kt
- FavoriteHeart.kt
- AnalyticsEvent
- TrackLocalDataSource
- TrackDetailUiState
- TrackLocalDataSourceImpl.kt
- ExperimentalCoroutinesApi
- Track
- TrackListRowEventHandler
- Navigator
- NavigationModule.kt
- TrackDetailUi
- TrackListFilter
- TrackListEventHandler
- EmptyContent.kt
- TrackListScreen.kt
- FakeNavigator
- AlbumsDomainModule.kt
- TrackingDomainModule.kt
- AlbumsDataModule.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumsPresenterModule.kt
- ResourceState
- TrackEntity
- TrackDetailEventHandler
- TrackListEventHandler
- LoadingContent.kt
- TrackIdChip.kt

## God Nodes (most connected - your core abstractions)

1. `Track` - 87 edges
2. `AnalyticsEvent` - 32 edges
3. `TrackServiceImpl` - 31 edges
4. `ResourceState` - 27 edges
5. `TrackListViewModel` - 23 edges
6. `TrackRepositoryAdapter` - 21 edges
7. `FakeTrackLocalDataSource` - 20 edges
8. `Navigator` - 20 edges
9. `TrackRepositoryPort` - 20 edges
10. `TrackingPort` - 20 edges

## Surprising Connections (you probably didn't know these)

- `NavigationHost()` --calls--> `TrackDetailScreen()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt →
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailScreen.kt
- `NavigationHost()` --calls--> `FavoriteTracksScreen()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt →
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/favorites/FavoriteTracksScreen.kt
- `NavigationHost()` --calls--> `EmptyContent()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt
- `TrackRepositoryAdapter` --implements--> `TrackRepositoryPort`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/repository/TrackRepositoryAdapter.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/TrackRepositoryPort.kt
- `TrackListViewModel` --references--> `RefreshTracksUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListViewModel.kt →
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshTracksUseCase.kt

## Import Cycles
- None detected.

## Communities (99 total, 78 thin omitted)

### Community 0 - "TrackDetailHeader.kt"

Cohesion: 0.18
Nodes (3): TrackThumbnail (), TrackThumbnailPreview (), TrackThumbnailUi

### Community 1 - "TrackRepositoryAdapter"

Cohesion: 0.22
Nodes (4): TrackRepositoryAdapter, FakeTrackLocalDataSource, FakeTrackRemoteDataSource, TrackRepositoryAdapterTest

### Community 3 - "TrackRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (6): TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto,
TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient ()

### Community 4 - "TrackListRow.kt"

Cohesion: 0.24
Nodes (5): TrackListItemUi, TrackChips (), TrackListRow (), TrackListRowPreview (), TrackRowBody ()

### Community 5 - "TrackListContent.kt"

Cohesion: 0.16
Nodes (7): AppendLoadingItem (), StaleBanner (), TrackList (), TrackListBody (), TrackListContent
(), TrackListContentPreview (), TrackListFilterChips ()

### Community 6 - "TrackLocalDataSourceImplTest.kt"

Cohesion: 0.06
Nodes (7): AlbumsLocalModule, AlbumsDatabase, CatalogMetadataDao, TrackDao, CatalogMetadataEntity,
TrackLocalDataSourceImplTest, ContextWrapper

### Community 7 - "TrackListViewModel.kt"
Cohesion: 0.11
Nodes (3): TrackListViewModel, FavoriteUpdateFailed, TrackListEffect

### Community 9 - ".createViewModel"

Cohesion: 0.19
Nodes (3): FakeTrackingPort, FakeTrackRepository, TrackListViewModelTest

### Community 11 - "TrackServiceImpl"

Cohesion: 0.12
Nodes (9): SetTrackFavoriteUseCase, FakeTrackingPort, FakeTrackRepository, ThrowingTrackingPort,
TrackUseCasesTest, TrackServiceImpl, FakeTrackRepository, TrackServiceImplTest (+1 more)

### Community 12 - "FakeAlbumRepository"
Cohesion: 0.16
Nodes (3): FakeTrackingPort, FakeTrackRepository, TrackDetailViewModelTest

### Community 13 - "AlbumFilter"
Cohesion: 0.22
Nodes (10): Error, Idle, Loading, Refreshing, Stale, TrackListError, CatalogRefreshFailed, FavoriteUpdateFailed (+2 more)

### Community 15 - "TrackDetailContent.kt"

Cohesion: 0.22
Nodes (3): TrackDetailContent(), TrackDetailContentPreview(), TrackDetailEventHandler

### Community 16 - "AlbumsTheme"

Cohesion: 0.19
Nodes (3): CustomChip(), CustomChipPreview(), AlbumsTheme()

### Community 21 - "TrackListViewModelTest.kt"

Cohesion: 0.05
Nodes (12): TrackRepositoryPort, TrackTest, TrackingPort, CapturingTrackingPort,
ThrowingTrackingPort, TrackingServiceImplTest, FakeNavigator, FakeTrackingPort (+4 more)

### Community 25 - "AnalyticsEvent"

Cohesion: 0.05
Nodes (15): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule,
ObserveFavoriteTracksUseCase, ObserveTracksUseCase, ObserveTrackUseCase, RefreshTracksUseCase,
TrackServicePort (+7 more)

### Community 26 - "TrackLocalDataSource"

Cohesion: 0.18
Nodes (3): TrackLocalDataSource, TrackRemoteDataSource, TrackDataSource

### Community 27 - "TrackDetailUiState"
Cohesion: 0.27
Nodes (8): Content, Error, Loading, NotFound, TrackDetailError, FavoriteUpdateFailed, LoadFailed, TrackDetailUiState

### Community 29 - "ExperimentalCoroutinesApi"
Cohesion: 0.38
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

### Community 36 - "TrackDetailUi"

Cohesion: 0.19
Nodes (4): TrackDetailPresenterMapper, TrackDetailUi, TrackDetailHeader (), TrackDetailHeaderPreview
()

### Community 37 - "TrackListFilter"

Cohesion: 0.40
Nodes (3): TrackListFilter, All, Favorites

### Community 53 - "ResourceState"
Cohesion: 0.21
Nodes (5): Error, Loading, NotFound, ResourceState, Success

## Knowledge Gaps

- **12 isolated node (s):** `CatalogRefreshed`, `CatalogViewed`, `FavoriteCatalogViewed`,
  `FavoriteToggled`, `TrackSelected` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 196 node (s) total have
  ≤1 connection when file, concept and rationale nodes are included.)
- **78 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated
  nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `TrackRepositoryAdapter`,
  `TrackRemoteDataSourceImplTest.kt`, `TrackDetailUi`, `TrackLocalDataSourceImplTest.kt`,
  `.createViewModel`, `TrackServiceImpl`, `FakeAlbumRepository`, `TrackRepositoryAdapter.kt`,
  `FavoriteTracksViewModel.kt`, `ResourceState`, `TrackListViewModelTest.kt`, `TrackEntity`,
  `AnalyticsEvent`, `TrackLocalDataSource`, `TrackLocalDataSourceImpl.kt`, `TrackServiceImpl.kt`?**
  _High betweenness centrality (0.266) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CatalogRefreshed`, `CatalogViewed`, `FavoriteCatalogViewed` to the rest of the
  system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `NavigationHost.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.12418300653594772 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `Navigator` to `NavigationHost.kt`, `NavigationModule.kt`,
  `TrackListViewModel.kt`, `NavigatorImpl.kt`, `FakeNavigator`, `FavoriteTracksViewModel.kt`,
  `TrackListViewModelTest.kt`?**
  _High betweenness centrality (0.092) - this node is a cross-community bridge._
- **Are the 8 inferred relationships involving `TrackServiceImpl` (e.g. with `.`
  ObserveFavoriteTracksUseCase delegates to favorites and tracks FavoriteCatalogViewed`()` and `.`
  ObserveTracksUseCase delegates to all tracks and tracks CatalogViewed`()`) actually correct?**
  _`TrackServiceImpl` has 8 INFERRED edges - model-reasoned connections that need verification._
- **Should `TrackRemoteDataSourceImplTest.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.07215686274509804 - nodes in this community are weakly interconnected._