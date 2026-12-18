# Graph Report - migrated  (2026-12-18)

## Corpus Check
- 101 files · ~23,939 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file(s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 161 files seen (27%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 858 nodes · 1744 edges · 109 communities (17 shown, 92 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 55 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `5d210715`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- AlbumDetailViewModel.kt
- AlbumListViewModel.kt
- MainActivity.kt
- .createViewModel
- ExampleUnitTest.kt
- AlbumListViewModelTest.kt
- Album
- AlbumRemoteDataSourceImplTest.kt
- AlbumDao
- AlbumsUseCaseModule
- AlbumsPresenterModule
- AlbumListEventHandler
- .createViewModel
- AlbumDetailContent.kt
- AlbumServiceImpl
- AlbumsDomainModule.kt
- AlbumsDataModule.kt
- AlbumLocalDataSourceImplTest.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumServicePort
- AlbumsNavigationHost.kt
- AlbumListEventHandler
- AlbumListUiState
- AlbumIdChip.kt
- AlbumsTheme
- AlbumListContent.kt
- FavoriteHeart.kt
- LoadingContent.kt
- AlbumFilter
- AlbumGroupingChip.kt
- AlbumDetailHeader.kt
- ErrorContent.kt
- AlbumListScreen.kt
- AlbumRepositoryPort
- AlbumListRow.kt
- FavoriteAlbumsViewModel.kt
- EmptyContent.kt
- MainDispatcherRule

## God Nodes (most connected - your core abstractions)
1. `Album` - 70 edges
2. `AlbumListViewModel` - 24 edges
3. `AnalyticsEvent` - 22 edges
4. `AlbumsTheme()` - 19 edges
5. `Navigator` - 18 edges
6. `AlbumServiceImpl` - 18 edges
7. `AlbumDao` - 17 edges
8. `AlbumRepositoryPort` - 15 edges
9. `AlbumRepositoryAdapter` - 15 edges
10. `FakeAlbumLocalDataSource` - 15 edges

## Surprising Connections (you probably didn't know these)
- `AlbumsNavigationHost()` --calls--> `EmptyContent()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/AlbumsNavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt
- `AlbumDetailViewModel` --references--> `SetAlbumFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/AlbumDetailViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetAlbumFavoriteUseCase.kt
- `AlbumListViewModel` --references--> `RefreshAlbumsUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshAlbumsUseCase.kt
- `AlbumListViewModel` --references--> `SetAlbumFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetAlbumFavoriteUseCase.kt
- `FakeAlbumRepository` --implements--> `AlbumRepositoryPort`  [EXTRACTED]
  application/albums/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/AlbumUseCasesTest.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/AlbumRepositoryPort.kt

## Import Cycles
- None detected.

## Communities (109 total, 92 thin omitted)

### Community 1 - "AlbumListViewModel.kt"
Cohesion: 0.12
Nodes (3): AlbumListViewModel, AlbumListEffect, FavoriteUpdateFailed

### Community 3 - ".createViewModel"
Cohesion: 0.22
Nodes (3): AlbumDetailViewModelTest, FakeAlbumRepository, FakeTrackingPort

### Community 15 - "Album"
Cohesion: 0.06
Nodes (10): ResourceStateTest, Album, AlbumTest, AlbumDataSource, AlbumLocalDataSource, AlbumRemoteDataSource, AlbumRepositoryAdapter, AlbumRepositoryAdapterTest (+2 more)

### Community 16 - "AlbumRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (7): AlbumRemoteDataSourceImpl, AlbumRemoteMapper, AlbumResponseDto, AlbumRemoteDataSourceImplTest, AlbumRemoteMapperTest, provideHttpClient(), AlbumDetailPresenterMapper

### Community 17 - "AlbumDao"
Cohesion: 0.05
Nodes (12): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule, TrackingDomainModule, AlbumsLocalModule, AlbumLocalDataSourceImpl, AlbumsDatabase, AlbumDao (+4 more)

### Community 29 - ".createViewModel"
Cohesion: 0.14
Nodes (4): AlbumListViewModelTest, FakeAlbumRepository, FakeNavigator, FakeTrackingPort

### Community 31 - "AlbumDetailContent.kt"
Cohesion: 0.14
Nodes (14): AlbumDetailBody(), AlbumDetailContent(), AlbumDetailContentPreview(), AlbumDetailEventHandler, FavoriteActionError(), AlbumDetailUi, AlbumDetailError, FavoriteUpdateFailed (+6 more)

### Community 32 - "AlbumServiceImpl"
Cohesion: 0.28
Nodes (4): AlbumUseCasesTest, FakeAlbumRepository, FakeTrackingPort, AlbumServiceImpl

### Community 36 - "AlbumLocalDataSourceImplTest.kt"
Cohesion: 0.11
Nodes (4): ConfigurationChangeTest, ExampleInstrumentedTest, AlbumLocalDataSourceImplTest, ContextWrapper

### Community 41 - "AlbumServicePort"
Cohesion: 0.07
Nodes (11): ObserveAlbumsUseCase, ObserveAlbumUseCase, RefreshAlbumsUseCase, SetAlbumFavoriteUseCase, AlbumServicePort, TrackingServicePort, AlbumSelected, AnalyticsEvent (+3 more)

### Community 52 - "AlbumsNavigationHost.kt"
Cohesion: 0.05
Nodes (8): AlbumsNavigationHost(), NavigationModule, NavigatorImpl, AlbumDetailDestination, AlbumDetailScreen(), FavoriteAlbumsDestination, FavoriteAlbumsScreen(), Navigator

### Community 58 - "AlbumListUiState"
Cohesion: 0.20
Nodes (10): AlbumListError, CatalogRefreshFailed, FavoriteUpdateFailed, AlbumListSyncState, AlbumListUiState, Error, Idle, Loading (+2 more)

### Community 67 - "AlbumListContent.kt"
Cohesion: 0.17
Nodes (7): AlbumFilterChips(), AlbumList(), AlbumListBody(), AlbumListContent(), AlbumListContentPreview(), AppendLoadingItem(), StaleBanner()

### Community 77 - "AlbumFilter"
Cohesion: 0.18
Nodes (7): AlbumsFilter, All, Favorites, AlbumListPresenterMapper, AlbumFilter, All, Favorites

### Community 79 - "AlbumDetailHeader.kt"
Cohesion: 0.15
Nodes (5): AlbumThumbnail(), AlbumThumbnailPreview(), AlbumThumbnailUi, AlbumDetailHeader(), AlbumDetailHeaderPreview()

### Community 81 - "ErrorContent.kt"
Cohesion: 0.38
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

### Community 85 - "AlbumListRow.kt"
Cohesion: 0.12
Nodes (6): AlbumListItemUi, AlbumListRow(), AlbumListRowEventHandler, AlbumListRowPreview(), AlbumListRowEventHandler, AlbumRowBody()

## Knowledge Gaps
- **17 isolated node(s):** `FavoriteUpdateFailed`, `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled`, `Idle` (+12 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 211 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **92 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `Album` to `AlbumServiceImpl`, `.observeAlbum`, `AlbumLocalDataSourceImplTest.kt`, `AlbumLocalDataSourceImplTest.kt`, `.createViewModel`, `AlbumServicePort`, `AlbumListViewModelTest.kt`, `AlbumFilter`, `AlbumRemoteDataSourceImplTest.kt`, `AlbumDao`, `AlbumRepositoryPort`, `.createViewModel`, `AlbumDetailContent.kt`?**
  _High betweenness centrality (0.214) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 3 INFERRED edges - model-reasoned connections that need verification._
- **What connects `FavoriteUpdateFailed`, `CatalogRefreshed`, `CatalogViewed` to the rest of the system?**
  _17 weakly-connected nodes found - possible missing edges._
- **Should `AlbumListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.12318840579710146 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `NavigationHost.kt` to `AlbumListViewModel.kt`, `FavoriteAlbumsViewModel.kt`, `.createViewModel`, `AlbumListViewModelTest.kt`?**
  _High betweenness centrality (0.083) - this node is a cross-community bridge._
- **Are the 7 inferred relationships involving `AlbumsTheme()` (e.g. with `.onCreate()` and `AlbumIdChipPreview()`) actually correct?**
  _`AlbumsTheme()` has 7 INFERRED edges - model-reasoned connections that need verification._
- **Should `Album` be split into smaller, more focused modules?**
  _Cohesion score 0.06409130816505706 - nodes in this community are weakly interconnected._