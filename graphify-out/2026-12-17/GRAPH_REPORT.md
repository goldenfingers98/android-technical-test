# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 96 files · ~20,823 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 41 file(s) not represented in the graph (top: .xml 21, .pro 9, (none) 4)
- WARNING: 41 of 150 files seen (27%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 769 nodes · 1540 edges · 94 communities (18 shown, 76 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 26 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `1a0521af`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- AlbumListViewModel.kt
- ConfigurationChangeTest.kt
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
- AlbumListViewModelTest.kt
- FavoriteHeart.kt
- AlbumsDomainModule.kt
- AlbumsDataModule.kt
- AlbumsDatabase
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumServicePort
- AlbumsNavigationHost.kt
- AlbumListEventHandler
- AlbumListRow.kt
- AlbumsTheme
- AlbumListContent.kt
- AlbumDetailContent.kt
- AlbumListEventHandler
- AlbumDetailHeader.kt
- ErrorContent.kt
- AlbumServiceImpl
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
- `AlbumRepositoryAdapter` --implements--> `AlbumRepositoryPort`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/repository/AlbumRepositoryAdapter.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/AlbumRepositoryPort.kt

## Import Cycles
- None detected.

## Communities (94 total, 76 thin omitted)

### Community 0 - "AlbumListViewModel.kt"
Cohesion: 0.05
Nodes (21): SetAlbumFavoriteUseCase, AlbumDetailViewModel, AlbumListViewModel, AlbumDetailError, FavoriteUpdateFailed, LoadFailed, AlbumDetailUiState, Content (+13 more)

### Community 3 - ".createViewModel"
Cohesion: 0.15
Nodes (3): AlbumDetailViewModelTest, FakeAlbumRepository, FakeTrackingPort

### Community 9 - "TrackingPort"
Cohesion: 0.29
Nodes (3): NoOpTrackingAdapter, TrackingModule, TrackingPort

### Community 15 - "Album"
Cohesion: 0.11
Nodes (4): AlbumRepositoryAdapter, AlbumRepositoryAdapterTest, FakeAlbumLocalDataSource, FakeAlbumRemoteDataSource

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

### Community 36 - "AlbumsDatabase"
Cohesion: 0.07
Nodes (7): TrackingDomainModule, AlbumsLocalModule, AlbumsDatabase, CatalogMetadataDao, CatalogMetadataEntity, AlbumLocalDataSourceImplTest, ContextWrapper

### Community 41 - "AlbumServicePort"
Cohesion: 0.15
Nodes (3): ObserveAlbumsUseCase, ObserveAlbumUseCase, AlbumServicePort

### Community 52 - "AlbumsNavigationHost.kt"
Cohesion: 0.06
Nodes (9): AlbumsNavigationHost(), NavigationModule, NavigatorImpl, AlbumDetailDestination, AlbumDetailScreen(), AlbumListDestination, AlbumListScreen(), AlbumListEventHandler (+1 more)

### Community 58 - "AlbumListRow.kt"
Cohesion: 0.14
Nodes (6): AlbumListItemUi, AlbumListRow(), AlbumListRowEventHandler, AlbumListRowPreview(), AlbumListRowEventHandler, AlbumRowBody()

### Community 66 - "AlbumsTheme"
Cohesion: 0.16
Nodes (3): AlbumGroupingChip(), AlbumGroupingChipPreview(), AlbumsTheme()

### Community 67 - "AlbumListContent.kt"
Cohesion: 0.12
Nodes (4): AlbumListContent(), AlbumListContentPreview(), LoadingContent(), LoadingContentPreview()

### Community 77 - "AlbumDetailContent.kt"
Cohesion: 0.27
Nodes (3): AlbumDetailContent(), AlbumDetailContentPreview(), AlbumDetailEventHandler

### Community 79 - "AlbumDetailHeader.kt"
Cohesion: 0.16
Nodes (5): AlbumThumbnail(), AlbumThumbnailPreview(), AlbumThumbnailUi, AlbumDetailHeader(), AlbumDetailHeaderPreview()

### Community 81 - "ErrorContent.kt"
Cohesion: 0.44
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

### Community 82 - "AlbumServiceImpl"
Cohesion: 0.28
Nodes (4): AlbumUseCasesTest, FakeAlbumRepository, FakeTrackingPort, AlbumServiceImpl

## Knowledge Gaps
- **12 isolated node(s):** `Loading`, `NotFound`, `Idle`, `Loading`, `Refreshing` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 178 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **76 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `AlbumDao` to `.createViewModel`, `AlbumsDatabase`, `AlbumServicePort`, `Album`, `AlbumRemoteDataSourceImplTest.kt`, `AlbumServiceImpl`, `AlbumTest.kt`, `AlbumServiceImpl.kt`, `.observeAlbum`, `.createViewModel`, `AlbumListViewModelTest.kt`?**
  _High betweenness centrality (0.238) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 3 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Loading`, `NotFound`, `Idle` to the rest of the system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `AlbumListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.053185271770894216 - nodes in this community are weakly interconnected._
- **Why does `AlbumListItemUi` connect `AlbumListRow.kt` to `AlbumListViewModel.kt`, `AlbumDao`, `AlbumListContent.kt`?**
  _High betweenness centrality (0.056) - this node is a cross-community bridge._
- **Should `Album` be split into smaller, more focused modules?**
  _Cohesion score 0.1064102564102564 - nodes in this community are weakly interconnected._
- **Why does `AlbumListViewModel` connect `AlbumListViewModel.kt` to `AlbumDao`, `AnalyticsEvent`, `AlbumsNavigationHost.kt`, `.createViewModel`?**
  _High betweenness centrality (0.055) - this node is a cross-community bridge._