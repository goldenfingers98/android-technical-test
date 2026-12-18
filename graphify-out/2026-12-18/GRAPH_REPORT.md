# Graph Report - migrated  (2026-12-18)

## Corpus Check
- 100 files · ~21,866 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 42 file(s) not represented in the graph (top: .xml 22, .pro 9, (none) 4)
- WARNING: 42 of 155 files seen (27%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 847 nodes · 1716 edges · 110 communities (19 shown, 91 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 49 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `df7e55c2`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- AlbumDetailViewModel.kt
- AlbumListViewModel.kt
- MainActivity.kt
- .createViewModel
- ExampleUnitTest.kt
- Album
- AlbumRemoteDataSourceImplTest.kt
- Album
- AlbumsUseCaseModule
- AlbumsPresenterModule
- AnalyticsEvent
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
- AlbumDetailScreen.kt
- AlbumsTheme
- AlbumListContent.kt
- LoadingContent.kt
- AlbumDetailUiState
- AlbumFilter
- TrackingPort
- AlbumListRow.kt
- ErrorContent.kt
- AlbumListScreen.kt
- NavigatorImpl.kt
- AlbumRepositoryPort
- AlbumListEventHandler
- FavoriteAlbumsViewModel.kt
- EmptyContent.kt
- SetAlbumFavoriteUseCase
- FavoriteAlbumsScreen.kt
- Navigator
- NavigationModule.kt

## God Nodes (most connected - your core abstractions)
1. `Album` - 70 edges
2. `AlbumListViewModel` - 24 edges
3. `AnalyticsEvent` - 21 edges
4. `AlbumsTheme()` - 19 edges
5. `AlbumServiceImpl` - 18 edges
6. `Navigator` - 18 edges
7. `AlbumDao` - 17 edges
8. `AlbumLocalDataSourceImpl` - 15 edges
9. `AlbumRepositoryAdapter` - 15 edges
10. `FakeAlbumLocalDataSource` - 15 edges

## Surprising Connections (you probably didn't know these)
- `AlbumsNavigationHost()` --calls--> `AlbumDetailScreen()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/AlbumsNavigationHost.kt → presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/AlbumDetailScreen.kt
- `AlbumsNavigationHost()` --calls--> `EmptyContent()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/AlbumsNavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt
- `AlbumDetailViewModel` --references--> `SetAlbumFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/AlbumDetailViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetAlbumFavoriteUseCase.kt
- `AlbumListViewModel` --references--> `RefreshAlbumsUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshAlbumsUseCase.kt
- `AlbumListViewModel` --references--> `SetAlbumFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetAlbumFavoriteUseCase.kt

## Import Cycles
- None detected.

## Communities (110 total, 91 thin omitted)

### Community 1 - "AlbumListViewModel.kt"
Cohesion: 0.12
Nodes (3): AlbumListViewModel, AlbumListEffect, FavoriteUpdateFailed

### Community 3 - ".createViewModel"
Cohesion: 0.20
Nodes (3): AlbumDetailViewModelTest, FakeAlbumRepository, FakeTrackingPort

### Community 15 - "Album"
Cohesion: 0.14
Nodes (4): AlbumRepositoryAdapter, AlbumRepositoryAdapterTest, FakeAlbumLocalDataSource, FakeAlbumRemoteDataSource

### Community 16 - "AlbumRemoteDataSourceImplTest.kt"
Cohesion: 0.06
Nodes (7): AlbumTest, AlbumRemoteDataSourceImpl, AlbumRemoteMapper, AlbumResponseDto, AlbumRemoteDataSourceImplTest, AlbumRemoteMapperTest, provideHttpClient()

### Community 17 - "Album"
Cohesion: 0.05
Nodes (10): ResourceStateTest, Album, AlbumDataSource, AlbumLocalDataSource, AlbumRemoteDataSource, AlbumLocalDataSourceImpl, AlbumDao, AlbumEntity (+2 more)

### Community 27 - "AnalyticsEvent"
Cohesion: 0.14
Nodes (8): RefreshAlbumsUseCase, TrackingServicePort, TrackingServiceImpl, AlbumSelected, AnalyticsEvent, CatalogRefreshed, CatalogViewed, FavoriteToggled

### Community 29 - ".createViewModel"
Cohesion: 0.11
Nodes (5): AlbumListViewModelTest, FakeAlbumRepository, FakeNavigator, FakeTrackingPort, MainDispatcherRule

### Community 31 - "AlbumDetailContent.kt"
Cohesion: 0.38
Nodes (5): AlbumDetailBody(), AlbumDetailContent(), AlbumDetailContentPreview(), AlbumDetailEventHandler, FavoriteActionError()

### Community 32 - "AlbumServiceImpl"
Cohesion: 0.28
Nodes (4): AlbumUseCasesTest, FakeAlbumRepository, FakeTrackingPort, AlbumServiceImpl

### Community 36 - "AlbumLocalDataSourceImplTest.kt"
Cohesion: 0.05
Nodes (9): ConfigurationChangeTest, ExampleInstrumentedTest, TrackingDomainModule, AlbumsLocalModule, AlbumsDatabase, CatalogMetadataDao, CatalogMetadataEntity, AlbumLocalDataSourceImplTest (+1 more)

### Community 41 - "AlbumServicePort"
Cohesion: 0.14
Nodes (3): ObserveAlbumsUseCase, ObserveAlbumUseCase, AlbumServicePort

### Community 58 - "AlbumListUiState"
Cohesion: 0.20
Nodes (10): AlbumListError, CatalogRefreshFailed, FavoriteUpdateFailed, AlbumListSyncState, AlbumListUiState, Error, Idle, Loading (+2 more)

### Community 66 - "AlbumsTheme"
Cohesion: 0.16
Nodes (3): AlbumGroupingChip(), AlbumGroupingChipPreview(), AlbumsTheme()

### Community 67 - "AlbumListContent.kt"
Cohesion: 0.17
Nodes (7): AlbumFilterChips(), AlbumList(), AlbumListBody(), AlbumListContent(), AlbumListContentPreview(), AppendLoadingItem(), StaleBanner()

### Community 74 - "AlbumDetailUiState"
Cohesion: 0.25
Nodes (8): AlbumDetailError, FavoriteUpdateFailed, LoadFailed, AlbumDetailUiState, Content, Error, Loading, NotFound

### Community 77 - "AlbumFilter"
Cohesion: 0.18
Nodes (7): AlbumsFilter, All, Favorites, AlbumListPresenterMapper, AlbumFilter, All, Favorites

### Community 78 - "TrackingPort"
Cohesion: 0.29
Nodes (3): NoOpTrackingAdapter, TrackingModule, TrackingPort

### Community 79 - "AlbumListRow.kt"
Cohesion: 0.06
Nodes (14): AlbumThumbnail(), AlbumThumbnailPreview(), AlbumThumbnailUi, FavoriteHeart(), FavoriteHeartUnselectedPreview(), AlbumDetailUi, AlbumListItemUi, AlbumDetailHeader() (+6 more)

### Community 81 - "ErrorContent.kt"
Cohesion: 0.38
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

## Knowledge Gaps
- **17 isolated node(s):** `FavoriteUpdateFailed`, `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled`, `Loading` (+12 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 205 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **91 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `Album` to `AlbumServiceImpl`, `.observeAlbum`, `.createViewModel`, `AlbumLocalDataSourceImplTest.kt`, `.observeAlbum`, `AlbumServicePort`, `AlbumListViewModelTest.kt`, `AlbumFilter`, `Album`, `AlbumRemoteDataSourceImplTest.kt`, `AlbumListRow.kt`, `AlbumRepositoryPort`, `.createViewModel`?**
  _High betweenness centrality (0.218) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 3 INFERRED edges - model-reasoned connections that need verification._
- **What connects `FavoriteUpdateFailed`, `CatalogRefreshed`, `CatalogViewed` to the rest of the system?**
  _17 weakly-connected nodes found - possible missing edges._
- **Should `AlbumListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.12318840579710146 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `Navigator` to `AlbumListViewModel.kt`, `AlbumListViewModelTest.kt`, `NavigationModule.kt`, `NavigatorImpl.kt`, `AlbumsNavigationHost.kt`, `FavoriteAlbumsViewModel.kt`, `.createViewModel`?**
  _High betweenness centrality (0.085) - this node is a cross-community bridge._
- **Are the 5 inferred relationships involving `AlbumsTheme()` (e.g. with `.onCreate()` and `AlbumThumbnailPreview()`) actually correct?**
  _`AlbumsTheme()` has 5 INFERRED edges - model-reasoned connections that need verification._
- **Should `Album` be split into smaller, more focused modules?**
  _Cohesion score 0.14015151515151514 - nodes in this community are weakly interconnected._