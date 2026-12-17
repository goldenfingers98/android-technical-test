# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 62 files · ~17,150 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 39 file(s) not represented in the graph (top: .xml 19, .pro 9, (none) 4)
- WARNING: 39 of 114 files seen (34%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 402 nodes · 724 edges · 60 communities (7 shown, 53 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 21 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `f6e8123b`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- AlbumDao
- ExampleInstrumentedTest.kt
- MainActivity.kt
- ExampleUnitTest.kt
- Album
- AlbumRemoteDataSourceImplTest.kt
- AlbumRepositoryAdapter
- AlbumsUseCaseModule
- AlbumsPresenterModule
- AlbumResponseDto
- AlbumTest.kt
- AlbumLocalDataSourceImplTest.kt
- AlbumsDomainModule.kt
- AlbumsDataModule.kt
- AlbumsDatabase
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumRepositoryPort
- AlbumAnalyticsEvent

## God Nodes (most connected - your core abstractions)
1. `Album` - 52 edges
2. `AlbumDao` - 17 edges
3. `AlbumRepositoryPort` - 17 edges
4. `AlbumEntity` - 15 edges
5. `AlbumRepositoryAdapter` - 15 edges
6. `FakeAlbumLocalDataSource` - 15 edges
7. `AlbumsDatabase` - 15 edges
8. `AlbumLocalDataSourceImpl` - 15 edges
9. `AlbumLocalDataSource` - 14 edges
10. `FakeAlbumRepository` - 12 edges

## Surprising Connections (you probably didn't know these)
- `AlbumRepositoryAdapter` --implements--> `AlbumRepositoryPort`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/repository/AlbumRepositoryAdapter.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/AlbumRepositoryPort.kt
- `ObserveAlbumUseCase` --references--> `AlbumRepositoryPort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/ObserveAlbumUseCase.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/AlbumRepositoryPort.kt
- `ObserveAlbumsUseCase` --references--> `AlbumRepositoryPort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/ObserveAlbumsUseCase.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/AlbumRepositoryPort.kt
- `RefreshAlbumsUseCase` --references--> `AlbumRepositoryPort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshAlbumsUseCase.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/AlbumRepositoryPort.kt
- `SetAlbumFavoriteUseCase` --references--> `AlbumRepositoryPort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetAlbumFavoriteUseCase.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/AlbumRepositoryPort.kt

## Import Cycles
- None detected.

## Communities (60 total, 53 thin omitted)

### Community 2 - "MainActivity.kt"
Cohesion: 0.08
Nodes (5): AppModule, Greeting(), GreetingPreview(), MainActivity, AndroidRecruitmentTestAppTheme()

### Community 15 - "Album"
Cohesion: 0.09
Nodes (7): Album, AlbumDataSource, AlbumLocalDataSource, AlbumRemoteDataSource, AlbumLocalDataSourceImpl, AlbumEntity, AlbumLocalMapper

### Community 16 - "AlbumRemoteDataSourceImplTest.kt"
Cohesion: 0.09
Nodes (4): AlbumRemoteDataSourceImpl, AlbumRemoteMapper, AlbumRemoteDataSourceImplTest, provideHttpClient()

### Community 17 - "AlbumRepositoryAdapter"
Cohesion: 0.25
Nodes (4): AlbumRepositoryAdapter, AlbumRepositoryAdapterTest, FakeAlbumLocalDataSource, FakeAlbumRemoteDataSource

### Community 36 - "AlbumsDatabase"
Cohesion: 0.13
Nodes (4): AlbumsLocalModule, AlbumsDatabase, CatalogMetadataDao, CatalogMetadataEntity

### Community 41 - "AlbumRepositoryPort"
Cohesion: 0.09
Nodes (7): ObserveAlbumsUseCase, ObserveAlbumUseCase, RefreshAlbumsUseCase, SetAlbumFavoriteUseCase, AlbumUseCasesTest, FakeAlbumRepository, AlbumRepositoryPort

### Community 59 - "AlbumAnalyticsEvent"
Cohesion: 0.18
Nodes (8): TrackAlbumAnalyticsEventUseCase, FakeAnalyticsPort, AlbumAnalyticsEvent, AlbumSelected, CatalogRefreshed, CatalogViewed, FavoriteToggled, AnalyticsPort

## Knowledge Gaps
- **4 isolated node(s):** `CatalogViewed`, `CatalogRefreshed`, `AlbumSelected`, `FavoriteToggled`
  These have ≤1 connection - possible missing edges. (Counts symbols only; 97 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **53 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `Album` to `AlbumLocalDataSourceImplTest.kt`, `AlbumRepositoryPort`, `AlbumRemoteDataSourceImplTest.kt`, `AlbumRepositoryAdapter`, `AlbumRepositoryAdapter.kt`, `AlbumResponseDto`, `AlbumTest.kt`?**
  _High betweenness centrality (0.216) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 3 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CatalogViewed`, `CatalogRefreshed`, `AlbumSelected` to the rest of the system?**
  _4 weakly-connected nodes found - possible missing edges._
- **Should `MainActivity.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.08333333333333333 - nodes in this community are weakly interconnected._
- **Why does `AlbumRepositoryPort` connect `AlbumRepositoryPort` to `AlbumRepositoryAdapter`, `AlbumRepositoryAdapter.kt`, `AlbumTest.kt`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._
- **Should `Album` be split into smaller, more focused modules?**
  _Cohesion score 0.08668076109936575 - nodes in this community are weakly interconnected._
- **Why does `AlbumsDatabase` connect `AlbumsDatabase` to `AlbumLocalDataSourceImplTest.kt`, `AlbumTest.kt`, `Album`?**
  _High betweenness centrality (0.040) - this node is a cross-community bridge._