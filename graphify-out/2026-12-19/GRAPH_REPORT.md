# Graph Report - migrated (2026-12-18)

## Corpus Check

- 102 files · ~29,533 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file (s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 162 files seen (27%) have no supported extractor and are missing from this graph
  entirely. It may look complete while representing only part of the codebase.

## Summary

- 1054 nodes · 1832 edges · 291 communities (19 shown, 272 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 29 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness

- Built from commit: `866aa9ee`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)

- TrackDetailViewModel.kt
- TrackListViewModel.kt
- MainActivity.kt
- .createViewModel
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
- TrackDao
- TrackDetailUi
- AlbumsDatabase
- AlbumChip.kt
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
- ResourceState
- TrackTest.kt
- TrackListEventHandler
- Track
- LoadingContent.kt
- TracksUseCaseModule.kt
- EmptyContent.kt
- TrackingDomainModule.kt
- TrackDetailEventHandler
- TrackServiceImpl
- NavigatorImpl.kt
- TrackListItemUi
- FavoriteTracksViewModel.kt
- TrackLocalMapper
- AlbumsTheme
- TrackDetailScreen.kt
- FavoriteTracksScreen.kt
- Navigator
- NavigationModule.kt
- MainDispatcherRule
- TrackIdChip.kt

## God Nodes (most connected - your core abstractions)

1. `Track` - 75 edges
2. `AlbumsTheme()` - 28 edges
3. `ResourceState` - 27 edges
4. `AnalyticsEvent` - 26 edges
5. `TrackServiceImpl` - 24 edges
6. `TrackListViewModel` - 23 edges
7. `Navigator` - 18 edges
8. `FakeTrackRepository` - 17 edges
9. `TrackRepositoryPort` - 17 edges
10. `AlbumFilter` - 17 edges

## Surprising Connections (you probably didn't know these)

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
- `TrackRepositoryAdapter` --implements--> `TrackRepositoryPort`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/repository/TrackRepositoryAdapter.kt →
  domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/TrackRepositoryPort.kt

## Import Cycles

- None detected.

## Communities (291 total, 272 thin omitted)

### Community 1 - "TrackListViewModel.kt"

Cohesion: 0.11
Nodes (3): TrackListViewModel, FavoriteUpdateFailed, TrackListEffect

### Community 9 - ".createViewModel"

Cohesion: 0.21
Nodes (3): FakeAlbumRepository, FakeTrackingPort, TrackDetailViewModelTest

### Community 15 - "Track"

Cohesion: 0.08
Nodes (7): TrackLocalDataSource, TrackRemoteDataSource, TrackDataSource, TrackRepositoryAdapter,
FakeTrackLocalDataSource, FakeTrackRemoteDataSource, TrackRepositoryAdapterTest

### Community 16 - "TrackRemoteDataSourceImplTest.kt"

Cohesion: 0.07
Nodes (6): TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto,
TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient ()

### Community 17 - "AnalyticsEvent"

Cohesion: 0.05
Nodes (21): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule, ObserveTracksUseCase,
ObserveTrackUseCase, RefreshTracksUseCase, SetTrackFavoriteUseCase, FakeTrackingPort (+13 more)

### Community 31 - "TrackDetailContent.kt"

Cohesion: 0.20
Nodes (3): TrackDetailContent (), TrackDetailContentPreview (), TrackDetailEventHandler

### Community 36 - "AlbumLocalDataSourceImplTest.kt"

Cohesion: 0.19
Nodes (4): FakeAlbumRepository, FakeNavigator, FakeTrackingPort, TrackListViewModelTest

### Community 54 - "TrackDetailUi"

Cohesion: 0.24
Nodes (4): TrackDetailPresenterMapper, TrackDetailUi, TrackDetailHeader (), TrackDetailHeaderPreview
()

### Community 67 - "TrackListContent.kt"

Cohesion: 0.17
Nodes (7): AlbumFilterChips (), AppendLoadingItem (), StaleBanner (), TrackList (), TrackListBody
(), TrackListContent (), TrackListContentPreview ()

### Community 76 - "TrackDetailUiState"

Cohesion: 0.27
Nodes (8): Content, Error, Loading, NotFound, TrackDetailError, FavoriteUpdateFailed, LoadFailed,
TrackDetailUiState

### Community 79 - "TrackDetailHeader.kt"

Cohesion: 0.16
Nodes (3): TrackThumbnail (), TrackThumbnailPreview (), TrackThumbnailUi

### Community 81 - "ErrorContent.kt"

Cohesion: 0.38
Nodes (3): ErrorContent (), ErrorContentPreview (), ErrorContentUiState

### Community 85 - "TrackListRow.kt"

Cohesion: 0.15
Nodes (7): TrackListItemUi, TrackChips (), TrackListRow (), TrackListRowEventHandler,
TrackListRowPreview (), TrackListRowEventHandler, TrackRowBody ()

### Community 94 - "TrackListUiState"

Cohesion: 0.20
Nodes (10): Error, Idle, Loading, Refreshing, Stale, TrackListError, CatalogRefreshFailed,
FavoriteUpdateFailed (+2 more)

### Community 104 - "ResourceState"

Cohesion: 0.17
Nodes (5): Error, Loading, NotFound, ResourceState, Success

### Community 111 - "Track"

Cohesion: 0.15
Nodes (3): TrackRepositoryPort, ResourceStateTest, Track

### Community 257 - "TrackServiceImpl"

Cohesion: 0.32
Nodes (3): TrackServiceImpl, FakeTrackRepository, TrackServiceImplTest

### Community 265 - "TrackListItemUi"

Cohesion: 0.18
Nodes (7): TracksFilter, All, Favorites, TrackListPresenterMapper, AlbumFilter, All, Favorites

### Community 269 - "AlbumsTheme"

Cohesion: 0.19
Nodes (3): CustomChip (), CustomChipPreview (), AlbumsTheme ()

## Knowledge Gaps

- **13 isolated node (s):** `Success`, `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled`,
  `TrackSelected` (+8 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 382 node (s) total have
  ≤1 connection when file, concept and rationale nodes are included.)
- **272 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated
  nodes.

## Suggested Questions

_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `TrackServiceImpl`, `.observeTrack`,
  `TrackLocalDataSourceImplTest.kt`, `.observeTrack`, `ResourceState`, `TrackTest.kt`,
  `TrackListItemUi`, `.createViewModel`, `TrackLocalMapper`, `Track`,
  `TrackRemoteDataSourceImplTest.kt`, `AnalyticsEvent`, `TrackListViewModelTest.kt`,
  `TrackLocalDataSourceImpl`, `TrackDetailUi`?**
  _High betweenness centrality (0.224) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite
  and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually
  correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Success`, `CatalogRefreshed`, `CatalogViewed` to the rest of the system?**
  _13 weakly-connected nodes found - possible missing edges._
- **Should `TrackListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.1076923076923077 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `Navigator` to `TrackListViewModel.kt`,
  `AlbumLocalDataSourceImplTest.kt`, `NavigatorImpl.kt`, `FavoriteTracksViewModel.kt`,
  `TrackListViewModelTest.kt`, `NavigationHost.kt`, `NavigationModule.kt`?**
  _High betweenness centrality (0.053) - this node is a cross-community bridge._
- **Are the 6 inferred relationships involving `TrackServiceImpl` (e.g. with `.`observeTrack
  forwards positive id and returns repository flow`()` and `.`observeTrack rejects non-positive ids
  without calling repository`()`) actually correct?**
  _`TrackServiceImpl` has 6 INFERRED edges - model-reasoned connections that need verification._
- **Should `Track` be split into smaller, more focused modules?**
  _Cohesion score 0.08 - nodes in this community are weakly interconnected._