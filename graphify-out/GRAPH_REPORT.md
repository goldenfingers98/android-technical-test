# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 93 files · ~20,710 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 40 file(s) not represented in the graph (top: .xml 20, .pro 9, (none) 4)
- WARNING: 40 of 146 files seen (27%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 723 nodes · 1463 edges · 91 communities (18 shown, 73 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 24 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `3945a445`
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
- AlbumsTheme
- AlbumsDomainModule.kt
- AlbumsDataModule.kt
- AlbumsDatabase
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumServiceImpl
- AlbumDetailScreen.kt
- AlbumListEventHandler
- AlbumListRow.kt
- AlbumListContent.kt
- AlbumDetailContent.kt
- AlbumServicePort
- AlbumThumbnail.kt
- AppModule.kt
- ErrorContent.kt
- AlbumDetailHeader.kt
- LoadingContent.kt
- ObserveAlbumsUseCase
- ObserveAlbumUseCase

## God Nodes (most connected - your core abstractions)
1. `Album` - 71 edges
2. `AlbumsTheme()` - 22 edges
3. `AnalyticsEvent` - 22 edges
4. `AlbumListViewModel` - 18 edges
5. `AlbumServiceImpl` - 18 edges
6. `AlbumDao` - 17 edges
7. `AlbumRepositoryAdapter` - 15 edges
8. `FakeAlbumLocalDataSource` - 15 edges
9. `AlbumLocalDataSourceImpl` - 15 edges
10. `AlbumEntity` - 15 edges

## Surprising Connections (you probably didn't know these)
- `SetAlbumFavoriteUseCase` --references--> `AlbumServicePort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetAlbumFavoriteUseCase.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/api/AlbumServicePort.kt
- `SetAlbumFavoriteUseCase` --references--> `TrackingServicePort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetAlbumFavoriteUseCase.kt → domain/tracking/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/tracking/ports/api/TrackingServicePort.kt
- `AlbumListViewModel` --references--> `RefreshAlbumsUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/AlbumListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshAlbumsUseCase.kt
- `NoOpTrackingAdapter` --implements--> `TrackingPort`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/di/AppModule.kt → domain/tracking/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/tracking/ports/spi/TrackingPort.kt
- `ObserveAlbumsUseCase` --references--> `AlbumServicePort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/ObserveAlbumsUseCase.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/api/AlbumServicePort.kt

## Import Cycles
- None detected.

## Communities (91 total, 73 thin omitted)

### Community 0 - "AlbumListViewModel.kt"
Cohesion: 0.05
Nodes (21): SetAlbumFavoriteUseCase, AlbumDetailViewModel, AlbumListViewModel, AlbumDetailError, FavoriteUpdateFailed, LoadFailed, AlbumDetailUiState, Content (+13 more)

### Community 2 - "MainActivity.kt"
Cohesion: 0.10
Nodes (4): Greeting(), GreetingPreview(), MainActivity, AndroidRecruitmentTestAppTheme()

### Community 15 - "Album"
Cohesion: 0.11
Nodes (5): AlbumRepositoryPort, AlbumRepositoryAdapter, AlbumRepositoryAdapterTest, FakeAlbumLocalDataSource, FakeAlbumRemoteDataSource

### Community 16 - "AlbumRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (7): AlbumRemoteDataSource, AlbumRemoteDataSourceImpl, AlbumRemoteMapper, AlbumResponseDto, AlbumRemoteDataSourceImplTest, AlbumRemoteMapperTest, provideHttpClient()

### Community 17 - "AlbumDao"
Cohesion: 0.06
Nodes (9): Album, AlbumDataSource, AlbumLocalDataSource, AlbumLocalDataSourceImpl, AlbumDao, AlbumEntity, AlbumLocalMapper, AlbumDetailPresenterMapper (+1 more)

### Community 27 - "AnalyticsEvent"
Cohesion: 0.15
Nodes (8): TrackingServicePort, TrackingPort, TrackingServiceImpl, AlbumSelected, AnalyticsEvent, CatalogRefreshed, CatalogViewed, FavoriteToggled

### Community 29 - ".createViewModel"
Cohesion: 0.26
Nodes (3): AlbumListViewModelTest, FakeAlbumRepository, FakeTrackingPort

### Community 31 - "AlbumListViewModelTest.kt"
Cohesion: 0.05
Nodes (5): ResourceStateTest, AlbumTest, AlbumDetailViewModelTest, FakeAlbumRepository, FakeTrackingPort

### Community 32 - "AlbumsTheme"
Cohesion: 0.16
Nodes (5): AlbumGroupingChip(), AlbumGroupingChipPreview(), FavoriteHeart(), FavoriteHeartUnselectedPreview(), AlbumsTheme()

### Community 36 - "AlbumsDatabase"
Cohesion: 0.07
Nodes (7): TrackingDomainModule, AlbumsLocalModule, AlbumsDatabase, CatalogMetadataDao, CatalogMetadataEntity, AlbumLocalDataSourceImplTest, ContextWrapper

### Community 41 - "AlbumServiceImpl"
Cohesion: 0.38
Nodes (4): AlbumUseCasesTest, FakeAlbumRepository, FakeTrackingPort, AlbumServiceImpl

### Community 58 - "AlbumListRow.kt"
Cohesion: 0.13
Nodes (6): AlbumListItemUi, AlbumListRow(), AlbumListRowEventHandler, AlbumListRowPreview(), AlbumListRowEventHandler, AlbumRowBody()

### Community 67 - "AlbumListContent.kt"
Cohesion: 0.10
Nodes (4): AlbumListContent(), AlbumListRowEventHandler, AlbumListContentPreview(), AlbumListEventHandler

### Community 77 - "AlbumDetailContent.kt"
Cohesion: 0.19
Nodes (5): AlbumDetailContent(), AlbumDetailContentPreview(), AlbumDetailEventHandler, EmptyContent(), EmptyContentPreview()

### Community 79 - "AlbumThumbnail.kt"
Cohesion: 0.29
Nodes (3): AlbumThumbnail(), AlbumThumbnailPreview(), AlbumThumbnailUi

### Community 80 - "AppModule.kt"
Cohesion: 0.31
Nodes (3): AppModule, AppTrackingModule, NoOpTrackingAdapter

### Community 81 - "ErrorContent.kt"
Cohesion: 0.38
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

### Community 82 - "AlbumDetailHeader.kt"
Cohesion: 0.38
Nodes (3): AlbumDetailUi, AlbumDetailHeader(), AlbumDetailHeaderPreview()

## Knowledge Gaps
- **12 isolated node(s):** `Idle`, `Loading`, `Refreshing`, `CatalogRefreshed`, `CatalogViewed` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 155 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **73 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `AlbumDao` to `AlbumsDatabase`, `AlbumServiceImpl`, `AlbumServicePort`, `Album`, `AlbumRemoteDataSourceImplTest.kt`, `AlbumServiceImpl.kt`, `ObserveAlbumsUseCase`, `ObserveAlbumUseCase`, `AlbumUseCasesTest.kt`, `.createViewModel`, `AlbumListViewModelTest.kt`?**
  _High betweenness centrality (0.281) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 3 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Idle`, `Loading`, `Refreshing` to the rest of the system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `AlbumListViewModel.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.05376972530683811 - nodes in this community are weakly interconnected._
- **Why does `AlbumListItemUi` connect `AlbumListRow.kt` to `AlbumListViewModel.kt`, `AlbumDao`, `AlbumListContent.kt`?**
  _High betweenness centrality (0.078) - this node is a cross-community bridge._
- **Should `MainActivity.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.1010752688172043 - nodes in this community are weakly interconnected._
- **Why does `AlbumDetailUiState` connect `AlbumListViewModel.kt` to `AlbumDetailContent.kt`, `AlbumListViewModelTest.kt`?**
  _High betweenness centrality (0.046) - this node is a cross-community bridge._