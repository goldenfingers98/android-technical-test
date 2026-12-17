# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 84 files · ~19,073 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 39 file(s) not represented in the graph (top: .xml 19, .pro 9, (none) 4)
- WARNING: 39 of 136 files seen (29%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 614 nodes · 1171 edges · 77 communities (12 shown, 65 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 22 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `c0aacf76`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- AlbumListViewModel.kt
- ExampleInstrumentedTest.kt
- MainActivity.kt
- ExampleUnitTest.kt
- Album
- AlbumRemoteDataSourceImplTest.kt
- AlbumDao
- AlbumsUseCaseModule
- AlbumsPresenterModule
- AnalyticsEvent
- .createViewModel
- AlbumListViewModelTest.kt
- .createViewModel
- AlbumsDomainModule.kt
- AlbumsDataModule.kt
- AlbumsDatabase
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumServiceImpl
- AlbumDetailScreen.kt
- AlbumListEventHandler
- AlbumDetailUiState

## God Nodes (most connected - your core abstractions)
1. `Album` - 71 edges
2. `AnalyticsEvent` - 22 edges
3. `AlbumServiceImpl` - 18 edges
4. `AlbumListViewModel` - 18 edges
5. `AlbumDao` - 17 edges
6. `AlbumServicePort` - 15 edges
7. `AlbumRepositoryAdapter` - 15 edges
8. `FakeAlbumLocalDataSource` - 15 edges
9. `AlbumEntity` - 15 edges
10. `AlbumsDatabase` - 15 edges

## Surprising Connections (you probably didn't know these)
- `ObserveAlbumsUseCase` --references--> `AlbumServicePort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/ObserveAlbumsUseCase.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/api/AlbumServicePort.kt
- `RefreshAlbumsUseCase` --references--> `AlbumServicePort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshAlbumsUseCase.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/api/AlbumServicePort.kt
- `AlbumListViewModel` --references--> `RefreshAlbumsUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshAlbumsUseCase.kt
- `SetAlbumFavoriteUseCase` --references--> `AlbumServicePort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetAlbumFavoriteUseCase.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/api/AlbumServicePort.kt
- `SetAlbumFavoriteUseCase` --references--> `TrackingServicePort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetAlbumFavoriteUseCase.kt → domain/tracking/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/tracking/ports/api/TrackingServicePort.kt

## Import Cycles
- None detected.

## Communities (77 total, 65 thin omitted)

### Community 0 - "AlbumListViewModel.kt"
Cohesion: 0.06
Nodes (13): SetAlbumFavoriteUseCase, AlbumDetailViewModel, AlbumListViewModel, AlbumListError, CatalogRefreshFailed, FavoriteUpdateFailed, AlbumListSyncState, AlbumListUiState (+5 more)

### Community 2 - "MainActivity.kt"
Cohesion: 0.09
Nodes (4): Greeting(), GreetingPreview(), MainActivity, AndroidRecruitmentTestAppTheme()

### Community 15 - "Album"
Cohesion: 0.08
Nodes (9): ResourceStateTest, Album, AlbumDataSource, AlbumLocalDataSource, AlbumRemoteDataSource, AlbumRepositoryAdapter, AlbumRepositoryAdapterTest, FakeAlbumLocalDataSource (+1 more)

### Community 16 - "AlbumRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (6): AlbumRemoteDataSourceImpl, AlbumRemoteMapper, AlbumResponseDto, AlbumRemoteDataSourceImplTest, AlbumRemoteMapperTest, provideHttpClient()

### Community 17 - "AlbumDao"
Cohesion: 0.10
Nodes (4): AlbumLocalDataSourceImpl, AlbumDao, AlbumEntity, AlbumLocalMapper

### Community 27 - "AnalyticsEvent"
Cohesion: 0.08
Nodes (13): AppModule, AppTrackingModule, NoOpTrackingAdapter, ObserveAlbumsUseCase, RefreshAlbumsUseCase, TrackingServicePort, TrackingPort, TrackingServiceImpl (+5 more)

### Community 29 - ".createViewModel"
Cohesion: 0.24
Nodes (3): AlbumListViewModelTest, FakeAlbumRepository, FakeTrackingPort

### Community 32 - ".createViewModel"
Cohesion: 0.21
Nodes (3): AlbumDetailViewModelTest, FakeAlbumRepository, FakeTrackingPort

### Community 36 - "AlbumsDatabase"
Cohesion: 0.07
Nodes (7): TrackingDomainModule, AlbumsLocalModule, AlbumsDatabase, CatalogMetadataDao, CatalogMetadataEntity, AlbumLocalDataSourceImplTest, ContextWrapper

### Community 41 - "AlbumServiceImpl"
Cohesion: 0.10
Nodes (6): ObserveAlbumUseCase, AlbumUseCasesTest, FakeAlbumRepository, FakeTrackingPort, AlbumServicePort, AlbumServiceImpl

### Community 52 - "AlbumDetailScreen.kt"
Cohesion: 0.10
Nodes (8): AlbumDetailScreen(), AlbumListScreen(), AlbumDetailContent(), AlbumDetailContentPreview(), AlbumDetailEventHandler, AlbumListContent(), AlbumListContentPreview(), AlbumListEventHandler

### Community 58 - "AlbumDetailUiState"
Cohesion: 0.12
Nodes (12): AlbumDetailPresenterMapper, AlbumListPresenterMapper, AlbumDetailUi, AlbumDetailError, FavoriteUpdateFailed, LoadFailed, AlbumDetailUiState, Content (+4 more)

## Knowledge Gaps
- **12 isolated node(s):** `CatalogViewed`, `CatalogRefreshed`, `FavoriteToggled`, `Idle`, `Loading` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 139 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **65 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `Album` to `.createViewModel`, `AlbumsDatabase`, `AlbumServiceImpl`, `AlbumRemoteDataSourceImplTest.kt`, `AlbumDao`, `AlbumDetailUiState`, `AnalyticsEvent`, `.createViewModel`, `AlbumListViewModelTest.kt`?**
  _High betweenness centrality (0.266) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 3 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CatalogViewed`, `CatalogRefreshed`, `FavoriteToggled` to the rest of the system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `AlbumListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.06448979591836734 - nodes in this community are weakly interconnected._
- **Why does `AnalyticsEvent` connect `AnalyticsEvent` to `AlbumListViewModel.kt`, `AlbumListViewModelTest.kt`?**
  _High betweenness centrality (0.068) - this node is a cross-community bridge._
- **Should `MainActivity.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.09113300492610837 - nodes in this community are weakly interconnected._
- **Why does `AlbumDetailUiState` connect `AlbumDetailUiState` to `AlbumListViewModel.kt`, `AlbumDetailScreen.kt`, `AlbumListViewModelTest.kt`?**
  _High betweenness centrality (0.056) - this node is a cross-community bridge._