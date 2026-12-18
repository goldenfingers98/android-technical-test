# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 98 files · ~21,214 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 42 file(s) not represented in the graph (top: .xml 22, .pro 9, (none) 4)
- WARNING: 42 of 153 files seen (27%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 806 nodes · 1621 edges · 96 communities (17 shown, 79 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 46 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `be7fb34e`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- AlbumListViewModel.kt
- AlbumDetailScreen.kt
- MainActivity.kt
- .createViewModel
- ExampleUnitTest.kt
- NavigatorImpl.kt
- Album
- AlbumRemoteDataSourceImplTest.kt
- AlbumDao
- AlbumsUseCaseModule
- AlbumsPresenterModule
- AlbumListViewModelTest.kt
- .createViewModel
- AlbumDetailUiState
- FavoriteHeart.kt
- AlbumsDomainModule.kt
- AlbumsDataModule.kt
- AlbumLocalDataSourceImplTest.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumServicePort
- AlbumsNavigationHost.kt
- AlbumListEventHandler
- AlbumListRow.kt
- AlbumsTheme
- AlbumListContent.kt
- LoadingContent.kt
- AlbumDetailContent.kt
- FavoriteAlbumsScreen.kt
- AlbumDetailHeader.kt
- ErrorContent.kt
- AlbumListScreen.kt
- AlbumGroupingChip.kt
- Navigator
- NavigationModule.kt

## God Nodes (most connected - your core abstractions)
1. `Album` - 71 edges
2. `AlbumListViewModel` - 22 edges
3. `AnalyticsEvent` - 21 edges
4. `AlbumsTheme()` - 20 edges
5. `AlbumServiceImpl` - 18 edges
6. `Navigator` - 18 edges
7. `AlbumListContent()` - 17 edges
8. `AlbumDao` - 17 edges
9. `AlbumServicePort` - 15 edges
10. `AlbumRepositoryPort` - 15 edges

## Surprising Connections (you probably didn't know these)
- `AlbumsNavigationHost()` --calls--> `AlbumDetailScreen()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/AlbumsNavigationHost.kt → presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/AlbumDetailScreen.kt
- `AlbumsNavigationHost()` --calls--> `EmptyContent()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/AlbumsNavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt
- `AlbumsNavigationHost()` --calls--> `FavoriteAlbumsScreen()`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/AlbumsNavigationHost.kt → presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/favorites/FavoriteAlbumsScreen.kt
- `AlbumsNavigationHost()` --calls--> `AlbumListScreen()`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/AlbumsNavigationHost.kt → presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListScreen.kt
- `AlbumsNavigationHost()` --references--> `Navigator`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/AlbumsNavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/navigation/Navigator.kt

## Import Cycles
- None detected.

## Communities (96 total, 79 thin omitted)

### Community 0 - "AlbumListViewModel.kt"
Cohesion: 0.05
Nodes (15): SetAlbumFavoriteUseCase, AlbumDetailViewModel, FavoriteAlbumsViewModel, AlbumListPresenterMapper, AlbumListViewModel, AlbumListError, CatalogRefreshFailed, FavoriteUpdateFailed (+7 more)

### Community 3 - ".createViewModel"
Cohesion: 0.15
Nodes (3): AlbumDetailViewModelTest, FakeAlbumRepository, FakeTrackingPort

### Community 15 - "Album"
Cohesion: 0.06
Nodes (10): ResourceStateTest, Album, AlbumTest, AlbumDataSource, AlbumLocalDataSource, AlbumRemoteDataSource, AlbumRepositoryAdapter, AlbumRepositoryAdapterTest (+2 more)

### Community 16 - "AlbumRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (6): AlbumRemoteDataSourceImpl, AlbumRemoteMapper, AlbumResponseDto, AlbumRemoteDataSourceImplTest, AlbumRemoteMapperTest, provideHttpClient()

### Community 17 - "AlbumDao"
Cohesion: 0.05
Nodes (10): TrackingDomainModule, AlbumsLocalModule, AlbumLocalDataSourceImpl, AlbumsDatabase, AlbumDao, CatalogMetadataDao, AlbumEntity, CatalogMetadataEntity (+2 more)

### Community 27 - "AlbumListViewModelTest.kt"
Cohesion: 0.05
Nodes (16): NoOpTrackingAdapter, TrackingModule, RefreshAlbumsUseCase, AlbumUseCasesTest, FakeAlbumRepository, FakeTrackingPort, AlbumRepositoryPort, AlbumServiceImpl (+8 more)

### Community 29 - ".createViewModel"
Cohesion: 0.13
Nodes (4): AlbumListViewModelTest, FakeAlbumRepository, FakeNavigator, FakeTrackingPort

### Community 31 - "AlbumDetailUiState"
Cohesion: 0.27
Nodes (8): AlbumDetailError, FavoriteUpdateFailed, LoadFailed, AlbumDetailUiState, Content, Error, Loading, NotFound

### Community 36 - "AlbumLocalDataSourceImplTest.kt"
Cohesion: 0.09
Nodes (4): ConfigurationChangeTest, ExampleInstrumentedTest, AlbumLocalDataSourceImplTest, ContextWrapper

### Community 41 - "AlbumServicePort"
Cohesion: 0.14
Nodes (3): ObserveAlbumsUseCase, ObserveAlbumUseCase, AlbumServicePort

### Community 53 - "AlbumListEventHandler"
Cohesion: 0.13
Nodes (4): AlbumDetailEventHandler, AlbumListEventHandler, AlbumListRowEventHandler, AlbumListRowEventHandler

### Community 58 - "AlbumListRow.kt"
Cohesion: 0.19
Nodes (4): AlbumListItemUi, AlbumListRow(), AlbumListRowPreview(), AlbumRowBody()

### Community 66 - "AlbumsTheme"
Cohesion: 0.18
Nodes (3): EmptyContent(), EmptyContentPreview(), AlbumsTheme()

### Community 67 - "AlbumListContent.kt"
Cohesion: 0.10
Nodes (4): AlbumListContent(), AlbumListRowEventHandler, AlbumListContentPreview(), AlbumListEventHandler

### Community 77 - "AlbumDetailContent.kt"
Cohesion: 0.24
Nodes (3): AlbumDetailContent(), AlbumDetailContentPreview(), AlbumDetailEventHandler

### Community 79 - "AlbumDetailHeader.kt"
Cohesion: 0.14
Nodes (6): AlbumThumbnail(), AlbumThumbnailPreview(), AlbumThumbnailUi, AlbumDetailUi, AlbumDetailHeader(), AlbumDetailHeaderPreview()

### Community 81 - "ErrorContent.kt"
Cohesion: 0.44
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

## Knowledge Gaps
- **12 isolated node(s):** `Idle`, `Loading`, `Refreshing`, `CatalogRefreshFailed`, `FavoriteUpdateFailed` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 186 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **79 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `Album` to `AlbumListViewModel.kt`, `.createViewModel`, `AlbumLocalDataSourceImplTest.kt`, `AlbumServicePort`, `AlbumRemoteDataSourceImplTest.kt`, `AlbumDao`, `AlbumListViewModelTest.kt`, `.createViewModel`?**
  _High betweenness centrality (0.238) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 3 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Idle`, `Loading`, `Refreshing` to the rest of the system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `AlbumListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.05268065268065268 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `Navigator` to `AlbumListViewModel.kt`, `NavigatorImpl.kt`, `AlbumsNavigationHost.kt`, `NavigationModule.kt`, `AlbumListViewModelTest.kt`, `.createViewModel`?**
  _High betweenness centrality (0.087) - this node is a cross-community bridge._
- **Are the 4 inferred relationships involving `AlbumsTheme()` (e.g. with `.onCreate()` and `AlbumThumbnailPreview()`) actually correct?**
  _`AlbumsTheme()` has 4 INFERRED edges - model-reasoned connections that need verification._
- **Should `Album` be split into smaller, more focused modules?**
  _Cohesion score 0.06409130816505706 - nodes in this community are weakly interconnected._