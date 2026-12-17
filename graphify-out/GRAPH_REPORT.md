# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 95 files · ~20,703 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 40 file(s) not represented in the graph (top: .xml 20, .pro 9, (none) 4)
- WARNING: 40 of 148 files seen (27%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 759 nodes · 1519 edges · 94 communities (18 shown, 76 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 26 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `688bda3e`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- AlbumListViewModel.kt
- ExampleInstrumentedTest.kt
- MainActivity.kt
- .createViewModel
- ExampleUnitTest.kt
- TrackingPort
- Album
- AlbumRemoteDataSourceImplTest.kt
- AlbumDao
- AlbumsUseCaseModule
- AlbumsPresenterModule
- AnalyticsEvent
- .createViewModel
- AlbumsTheme
- AlbumsDomainModule.kt
- AlbumsDataModule.kt
- AlbumsDatabase
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumServiceImpl
- AlbumsNavigationHost.kt
- AlbumListEventHandler
- AlbumListRow.kt
- AlbumsTheme
- AlbumListContent.kt
- AlbumDetailContent.kt
- AlbumListEventHandler
- AlbumThumbnail.kt
- ErrorContent.kt
- AlbumGroupingChip.kt
- EmptyContent.kt
- AlbumTest.kt

## God Nodes (most connected - your core abstractions)
1. `Album` - 71 edges
2. `AlbumsTheme()` - 23 edges
3. `AnalyticsEvent` - 22 edges
4. `AlbumListViewModel` - 18 edges
5. `AlbumServiceImpl` - 18 edges
6. `AlbumDao` - 17 edges
7. `AlbumRepositoryPort` - 15 edges
8. `AlbumRepositoryAdapter` - 15 edges
9. `FakeAlbumLocalDataSource` - 15 edges
10. `AlbumLocalDataSourceImpl` - 15 edges

## Surprising Connections (you probably didn't know these)
- `SetAlbumFavoriteUseCase` --references--> `AlbumServicePort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetAlbumFavoriteUseCase.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/api/AlbumServicePort.kt
- `SetAlbumFavoriteUseCase` --references--> `TrackingServicePort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetAlbumFavoriteUseCase.kt → domain/tracking/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/tracking/ports/api/TrackingServicePort.kt
- `AlbumListViewModel` --references--> `RefreshAlbumsUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshAlbumsUseCase.kt
- `FakeAlbumRepository` --implements--> `AlbumRepositoryPort`  [EXTRACTED]
  application/albums/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/AlbumUseCasesTest.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/AlbumRepositoryPort.kt
- `FakeAlbumRepository` --implements--> `AlbumRepositoryPort`  [EXTRACTED]
  presentation/albums/presenter/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/AlbumDetailViewModelTest.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/AlbumRepositoryPort.kt

## Import Cycles
- None detected.

## Communities (94 total, 76 thin omitted)

### Community 0 - "AlbumListViewModel.kt"
Cohesion: 0.05
Nodes (21): SetAlbumFavoriteUseCase, AlbumDetailViewModel, AlbumListViewModel, AlbumDetailError, FavoriteUpdateFailed, LoadFailed, AlbumDetailUiState, Content (+13 more)

### Community 3 - ".createViewModel"
Cohesion: 0.23
Nodes (3): AlbumDetailViewModelTest, FakeAlbumRepository, FakeTrackingPort

### Community 9 - "TrackingPort"
Cohesion: 0.29
Nodes (3): NoOpTrackingAdapter, TrackingModule, TrackingPort

### Community 15 - "Album"
Cohesion: 0.11
Nodes (5): AlbumRepositoryPort, AlbumRepositoryAdapter, AlbumRepositoryAdapterTest, FakeAlbumLocalDataSource, FakeAlbumRemoteDataSource

### Community 16 - "AlbumRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (6): AlbumRemoteDataSourceImpl, AlbumRemoteMapper, AlbumResponseDto, AlbumRemoteDataSourceImplTest, AlbumRemoteMapperTest, provideHttpClient()

### Community 17 - "AlbumDao"
Cohesion: 0.05
Nodes (12): ResourceStateTest, Album, AlbumDataSource, AlbumLocalDataSource, AlbumRemoteDataSource, AlbumLocalDataSourceImpl, AlbumDao, AlbumEntity (+4 more)

### Community 27 - "AnalyticsEvent"
Cohesion: 0.13
Nodes (8): RefreshAlbumsUseCase, TrackingServicePort, TrackingServiceImpl, AlbumSelected, AnalyticsEvent, CatalogRefreshed, CatalogViewed, FavoriteToggled

### Community 29 - ".createViewModel"
Cohesion: 0.24
Nodes (3): AlbumListViewModelTest, FakeAlbumRepository, FakeTrackingPort

### Community 32 - "AlbumsTheme"
Cohesion: 0.15
Nodes (4): FavoriteHeart(), FavoriteHeartUnselectedPreview(), AlbumDetailHeader(), AlbumDetailHeaderPreview()

### Community 36 - "AlbumsDatabase"
Cohesion: 0.07
Nodes (7): TrackingDomainModule, AlbumsLocalModule, AlbumsDatabase, CatalogMetadataDao, CatalogMetadataEntity, AlbumLocalDataSourceImplTest, ContextWrapper

### Community 41 - "AlbumServiceImpl"
Cohesion: 0.09
Nodes (7): ObserveAlbumsUseCase, ObserveAlbumUseCase, AlbumUseCasesTest, FakeAlbumRepository, FakeTrackingPort, AlbumServicePort, AlbumServiceImpl

### Community 52 - "AlbumsNavigationHost.kt"
Cohesion: 0.06
Nodes (9): AlbumsNavigationHost(), NavigationModule, NavigatorImpl, AlbumDetailDestination, AlbumDetailScreen(), AlbumListDestination, AlbumListScreen(), AlbumListEventHandler (+1 more)

### Community 53 - "AlbumListEventHandler"
Cohesion: 0.14
Nodes (4): AlbumDetailEventHandler, AlbumListEventHandler, AlbumListRowEventHandler, AlbumListRowEventHandler

### Community 58 - "AlbumListRow.kt"
Cohesion: 0.19
Nodes (4): AlbumListItemUi, AlbumListRow(), AlbumListRowPreview(), AlbumRowBody()

### Community 67 - "AlbumListContent.kt"
Cohesion: 0.12
Nodes (4): AlbumListContent(), AlbumListContentPreview(), LoadingContent(), LoadingContentPreview()

### Community 77 - "AlbumDetailContent.kt"
Cohesion: 0.24
Nodes (3): AlbumDetailContent(), AlbumDetailContentPreview(), AlbumDetailEventHandler

### Community 79 - "AlbumThumbnail.kt"
Cohesion: 0.33
Nodes (3): AlbumThumbnail(), AlbumThumbnailPreview(), AlbumThumbnailUi

### Community 81 - "ErrorContent.kt"
Cohesion: 0.44
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

## Knowledge Gaps
- **12 isolated node(s):** `Loading`, `NotFound`, `Idle`, `Loading`, `Refreshing` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 174 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **76 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `AlbumDao` to `.createViewModel`, `AlbumsDatabase`, `AlbumServiceImpl`, `Album`, `AlbumRemoteDataSourceImplTest.kt`, `AlbumTest.kt`, `.observeAlbum`, `.observeAlbum`, `.createViewModel`, `AlbumListViewModelTest.kt`?**
  _High betweenness centrality (0.263) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 3 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Loading`, `NotFound`, `Idle` to the rest of the system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `AlbumListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.053185271770894216 - nodes in this community are weakly interconnected._
- **Why does `AlbumListItemUi` connect `AlbumListRow.kt` to `AlbumListViewModel.kt`, `AlbumDao`, `AlbumListContent.kt`?**
  _High betweenness centrality (0.070) - this node is a cross-community bridge._
- **Should `Album` be split into smaller, more focused modules?**
  _Cohesion score 0.10975609756097561 - nodes in this community are weakly interconnected._
- **Why does `AlbumListViewModel` connect `AlbumListViewModel.kt` to `AlbumDao`, `AnalyticsEvent`, `AlbumsNavigationHost.kt`, `.createViewModel`?**
  _High betweenness centrality (0.057) - this node is a cross-community bridge._