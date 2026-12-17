# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 78 files · ~18,883 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 39 file(s) not represented in the graph (top: .xml 19, .pro 9, (none) 4)
- WARNING: 39 of 130 files seen (30%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 551 nodes · 1097 edges · 62 communities (11 shown, 51 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 25 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `e8a5596a`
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
- .createViewModel
- AlbumListViewModelTest.kt
- AlbumLocalDataSourceImplTest.kt
- AlbumsDomainModule.kt
- AlbumsDataModule.kt
- AlbumsDatabase
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumRepositoryPort
- AlbumDetailScreen.kt
- AlbumListEventHandler
- AlbumDetailUiState
- AlbumLocalDataSourceImpl

## God Nodes (most connected - your core abstractions)
1. `Album` - 65 edges
2. `AlbumRepositoryPort` - 21 edges
3. `AlbumListViewModel` - 19 edges
4. `AlbumAnalyticsEvent` - 18 edges
5. `AlbumDao` - 17 edges
6. `AlbumLocalDataSourceImpl` - 15 edges
7. `AlbumRepositoryAdapter` - 15 edges
8. `FakeAlbumLocalDataSource` - 15 edges
9. `AlbumsDatabase` - 15 edges
10. `AlbumEntity` - 15 edges

## Surprising Connections (you probably didn't know these)
- `AlbumDetailViewModel` --references--> `TrackAlbumAnalyticsEventUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/AlbumDetailViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/TrackAlbumAnalyticsEventUseCase.kt
- `FakeAlbumRepository` --implements--> `AlbumRepositoryPort`  [EXTRACTED]
  presentation/albums/presenter/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/AlbumDetailViewModelTest.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/AlbumRepositoryPort.kt
- `FakeAnalyticsPort` --implements--> `AnalyticsPort`  [EXTRACTED]
  presentation/albums/presenter/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/AlbumDetailViewModelTest.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/AnalyticsPort.kt
- `AlbumListViewModel` --references--> `RefreshAlbumsUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshAlbumsUseCase.kt
- `AlbumListViewModel` --references--> `TrackAlbumAnalyticsEventUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/TrackAlbumAnalyticsEventUseCase.kt

## Import Cycles
- None detected.

## Communities (62 total, 51 thin omitted)

### Community 0 - "AlbumListViewModel.kt"
Cohesion: 0.07
Nodes (13): SetAlbumFavoriteUseCase, AlbumDetailViewModel, AlbumListViewModel, AlbumListError, CatalogRefreshFailed, FavoriteUpdateFailed, AlbumListSyncState, AlbumListUiState (+5 more)

### Community 2 - "MainActivity.kt"
Cohesion: 0.09
Nodes (4): Greeting(), GreetingPreview(), MainActivity, AndroidRecruitmentTestAppTheme()

### Community 15 - "Album"
Cohesion: 0.09
Nodes (9): ResourceStateTest, Album, AlbumDataSource, AlbumLocalDataSource, AlbumRemoteDataSource, AlbumRepositoryAdapter, AlbumRepositoryAdapterTest, FakeAlbumLocalDataSource (+1 more)

### Community 16 - "AlbumRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (6): AlbumRemoteDataSourceImpl, AlbumRemoteMapper, AlbumResponseDto, AlbumRemoteDataSourceImplTest, AlbumRemoteMapperTest, provideHttpClient()

### Community 17 - "AlbumDao"
Cohesion: 0.11
Nodes (5): AlbumDao, AlbumEntity, AlbumLocalMapper, AlbumListPresenterMapper, AlbumListItemUi

### Community 29 - ".createViewModel"
Cohesion: 0.17
Nodes (6): AlbumDetailViewModelTest, FakeAlbumRepository, FakeAnalyticsPort, AlbumListViewModelTest, FakeAlbumRepository, FakeAnalyticsPort

### Community 31 - "AlbumListViewModelTest.kt"
Cohesion: 0.07
Nodes (10): TrackAlbumAnalyticsEventUseCase, AlbumUseCasesTest, FakeAnalyticsPort, AlbumAnalyticsEvent, AlbumSelected, CatalogRefreshed, CatalogViewed, FavoriteToggled (+2 more)

### Community 36 - "AlbumsDatabase"
Cohesion: 0.10
Nodes (7): AppAnalyticsModule, AppModule, NoOpAnalyticsAdapter, AlbumsLocalModule, AlbumsDatabase, CatalogMetadataDao, CatalogMetadataEntity

### Community 41 - "AlbumRepositoryPort"
Cohesion: 0.09
Nodes (5): ObserveAlbumsUseCase, ObserveAlbumUseCase, RefreshAlbumsUseCase, FakeAlbumRepository, AlbumRepositoryPort

### Community 52 - "AlbumDetailScreen.kt"
Cohesion: 0.11
Nodes (8): AlbumDetailScreen(), AlbumListScreen(), AlbumDetailContent(), AlbumDetailContentPreview(), AlbumDetailEventHandler, AlbumListContent(), AlbumListContentPreview(), AlbumListEventHandler

### Community 58 - "AlbumDetailUiState"
Cohesion: 0.17
Nodes (10): AlbumDetailPresenterMapper, AlbumDetailUi, AlbumDetailError, FavoriteUpdateFailed, LoadFailed, AlbumDetailUiState, Content, Error (+2 more)

## Knowledge Gaps
- **13 isolated node(s):** `LoadFailed`, `FavoriteUpdateFailed`, `Loading`, `NotFound`, `Idle` (+8 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 121 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **51 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `Album` to `AlbumListViewModel.kt`, `AlbumLocalDataSourceImplTest.kt`, `AlbumRepositoryPort`, `AlbumRemoteDataSourceImplTest.kt`, `AlbumDao`, `AlbumDetailUiState`, `AlbumLocalDataSourceImpl`, `.createViewModel`, `AlbumListViewModelTest.kt`?**
  _High betweenness centrality (0.232) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 3 INFERRED edges - model-reasoned connections that need verification._
- **What connects `LoadFailed`, `FavoriteUpdateFailed`, `Loading` to the rest of the system?**
  _13 weakly-connected nodes found - possible missing edges._
- **Should `AlbumListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.07400555041628122 - nodes in this community are weakly interconnected._
- **Why does `AlbumAnalyticsEvent` connect `AlbumListViewModelTest.kt` to `AlbumListViewModel.kt`, `AlbumsDatabase`?**
  _High betweenness centrality (0.061) - this node is a cross-community bridge._
- **Should `MainActivity.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.09113300492610837 - nodes in this community are weakly interconnected._
- **Why does `AnalyticsPort` connect `AlbumListViewModelTest.kt` to `AlbumsDatabase`, `.createViewModel`?**
  _High betweenness centrality (0.045) - this node is a cross-community bridge._