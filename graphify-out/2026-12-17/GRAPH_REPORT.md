# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 74 files · ~18,212 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 39 file(s) not represented in the graph (top: .xml 19, .pro 9, (none) 4)
- WARNING: 39 of 126 files seen (31%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 497 nodes · 935 edges · 62 communities (9 shown, 53 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 23 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `c3bcf346`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- AlbumListViewModel.kt
- ExampleInstrumentedTest.kt
- MainActivity.kt
- ExampleUnitTest.kt
- Album
- AlbumRemoteDataSourceImplTest.kt
- AlbumRepositoryAdapter
- AlbumsUseCaseModule
- AlbumsPresenterModule
- .createViewModel
- AlbumTest.kt
- AlbumLocalDataSourceImplTest.kt
- AlbumsDomainModule.kt
- AlbumsDataModule.kt
- AlbumsDatabase
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumRepositoryPort
- AlbumListEventHandler
- AlbumAnalyticsEvent

## God Nodes (most connected - your core abstractions)
1. `Album` - 58 edges
2. `AlbumListViewModel` - 19 edges
3. `AlbumRepositoryPort` - 19 edges
4. `AlbumDao` - 17 edges
5. `AlbumLocalDataSourceImpl` - 15 edges
6. `AlbumEntity` - 15 edges
7. `AlbumRepositoryAdapter` - 15 edges
8. `FakeAlbumLocalDataSource` - 15 edges
9. `AlbumsDatabase` - 15 edges
10. `AlbumAnalyticsEvent` - 15 edges

## Surprising Connections (you probably didn't know these)
- `AlbumListViewModel` --references--> `RefreshAlbumsUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshAlbumsUseCase.kt
- `AlbumListViewModel` --references--> `SetAlbumFavoriteUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetAlbumFavoriteUseCase.kt
- `AlbumListViewModel` --references--> `TrackAlbumAnalyticsEventUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/TrackAlbumAnalyticsEventUseCase.kt
- `FakeAlbumRepository` --implements--> `AlbumRepositoryPort`  [EXTRACTED]
  presentation/albums/presenter/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListViewModelTest.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/AlbumRepositoryPort.kt
- `FakeAnalyticsPort` --implements--> `AnalyticsPort`  [EXTRACTED]
  presentation/albums/presenter/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListViewModelTest.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/AnalyticsPort.kt

## Import Cycles
- None detected.

## Communities (62 total, 53 thin omitted)

### Community 0 - "AlbumListViewModel.kt"
Cohesion: 0.08
Nodes (12): AlbumListScreen(), AlbumListViewModel, AlbumListError, CatalogRefreshFailed, FavoriteUpdateFailed, AlbumListSyncState, AlbumListUiState, Error (+4 more)

### Community 2 - "MainActivity.kt"
Cohesion: 0.07
Nodes (7): Greeting(), GreetingPreview(), MainActivity, AndroidRecruitmentTestAppTheme(), AlbumListContent(), AlbumListContentPreview(), AlbumListEventHandler

### Community 15 - "Album"
Cohesion: 0.07
Nodes (8): Album, AlbumDataSource, AlbumLocalDataSource, AlbumRemoteDataSource, AlbumLocalDataSourceImpl, AlbumLocalMapper, AlbumListPresenterMapper, AlbumListItemUi

### Community 16 - "AlbumRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (6): AlbumRemoteDataSourceImpl, AlbumRemoteMapper, AlbumResponseDto, AlbumRemoteDataSourceImplTest, AlbumRemoteMapperTest, provideHttpClient()

### Community 17 - "AlbumRepositoryAdapter"
Cohesion: 0.21
Nodes (4): AlbumRepositoryAdapter, AlbumRepositoryAdapterTest, FakeAlbumLocalDataSource, FakeAlbumRemoteDataSource

### Community 29 - ".createViewModel"
Cohesion: 0.19
Nodes (3): AlbumListViewModelTest, FakeAlbumRepository, FakeAnalyticsPort

### Community 36 - "AlbumsDatabase"
Cohesion: 0.09
Nodes (6): AlbumsLocalModule, AlbumsDatabase, AlbumDao, CatalogMetadataDao, AlbumEntity, CatalogMetadataEntity

### Community 41 - "AlbumRepositoryPort"
Cohesion: 0.09
Nodes (7): ObserveAlbumsUseCase, ObserveAlbumUseCase, RefreshAlbumsUseCase, SetAlbumFavoriteUseCase, AlbumUseCasesTest, FakeAlbumRepository, AlbumRepositoryPort

### Community 59 - "AlbumAnalyticsEvent"
Cohesion: 0.12
Nodes (11): AppAnalyticsModule, AppModule, NoOpAnalyticsAdapter, TrackAlbumAnalyticsEventUseCase, FakeAnalyticsPort, AlbumAnalyticsEvent, AlbumSelected, CatalogRefreshed (+3 more)

## Knowledge Gaps
- **9 isolated node(s):** `Idle`, `Loading`, `Refreshing`, `CatalogRefreshFailed`, `FavoriteUpdateFailed` (+4 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 127 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **53 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `Album` to `AlbumLocalDataSourceImplTest.kt`, `AlbumRepositoryPort`, `AlbumRemoteDataSourceImplTest.kt`, `AlbumRepositoryAdapter`, `.createViewModel`, `AlbumTest.kt`?**
  _High betweenness centrality (0.227) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 3 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Idle`, `Loading`, `Refreshing` to the rest of the system?**
  _9 weakly-connected nodes found - possible missing edges._
- **Should `AlbumListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.08097165991902834 - nodes in this community are weakly interconnected._
- **Why does `AlbumAnalyticsEvent` connect `AlbumAnalyticsEvent` to `AlbumTest.kt`?**
  _High betweenness centrality (0.061) - this node is a cross-community bridge._
- **Should `MainActivity.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.06829268292682927 - nodes in this community are weakly interconnected._
- **Why does `AnalyticsPort` connect `AlbumAnalyticsEvent` to `.createViewModel`, `AlbumTest.kt`?**
  _High betweenness centrality (0.051) - this node is a cross-community bridge._