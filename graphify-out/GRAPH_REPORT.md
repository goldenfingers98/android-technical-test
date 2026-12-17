# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 54 files · ~16,544 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 39 file(s) not represented in the graph (top: .xml 19, .pro 9, (none) 4)
- WARNING: 39 of 106 files seen (37%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 346 nodes · 606 edges · 59 communities (4 shown, 55 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 15 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `d99a3799`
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
- AlbumLocalDataSourceImpl
- AlbumRepositoryAdapter.kt

## God Nodes (most connected - your core abstractions)
1. `Album` - 43 edges
2. `AlbumDao` - 17 edges
3. `AlbumRepositoryAdapter` - 15 edges
4. `FakeAlbumLocalDataSource` - 15 edges
5. `AlbumLocalDataSourceImpl` - 15 edges
6. `AlbumEntity` - 15 edges
7. `AlbumsDatabase` - 15 edges
8. `AlbumLocalDataSource` - 14 edges
9. `AlbumResponseDto` - 12 edges
10. `AlbumLocalDataSourceImplTest` - 12 edges

## Surprising Connections (you probably didn't know these)
- `AlbumRepositoryAdapter` --implements--> `AlbumRepositoryPort`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/repository/AlbumRepositoryAdapter.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/AlbumRepositoryPort.kt
- `AlbumRemoteMapperTest` --calls--> `AlbumRemoteMapper`  [INFERRED]
  infrastructure/albums/album-remote-datasource/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/remote/mapper/AlbumRemoteMapperTest.kt → infrastructure/albums/album-remote-datasource/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/remote/mapper/AlbumRemoteMapper.kt
- `AlbumRepositoryAdapter` --references--> `AlbumRemoteDataSource`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/repository/AlbumRepositoryAdapter.kt → infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/datasource/remote/AlbumRemoteDataSource.kt
- `FakeAlbumRemoteDataSource` --implements--> `AlbumRemoteDataSource`  [EXTRACTED]
  infrastructure/albums/album-data/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/repository/AlbumRepositoryAdapterTest.kt → infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/datasource/remote/AlbumRemoteDataSource.kt
- `AlbumRepositoryAdapter` --references--> `AlbumLocalDataSource`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/repository/AlbumRepositoryAdapter.kt → infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/datasource/local/AlbumLocalDataSource.kt

## Import Cycles
- None detected.

## Communities (59 total, 55 thin omitted)

### Community 2 - "MainActivity.kt"
Cohesion: 0.08
Nodes (5): AppModule, Greeting(), GreetingPreview(), MainActivity, AndroidRecruitmentTestAppTheme()

### Community 15 - "Album"
Cohesion: 0.09
Nodes (8): Album, AlbumDataSource, AlbumLocalDataSource, AlbumRemoteDataSource, AlbumEntity, AlbumLocalMapper, AlbumRemoteDataSourceImpl, AlbumRemoteMapper

### Community 17 - "AlbumRepositoryAdapter"
Cohesion: 0.25
Nodes (4): AlbumRepositoryAdapter, AlbumRepositoryAdapterTest, FakeAlbumLocalDataSource, FakeAlbumRemoteDataSource

### Community 36 - "AlbumsDatabase"
Cohesion: 0.13
Nodes (4): AlbumsLocalModule, AlbumsDatabase, CatalogMetadataDao, CatalogMetadataEntity

## Knowledge Gaps
- **55 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `Album` to `AlbumLocalDataSourceImplTest.kt`, `AlbumLocalDataSourceImpl`, `AlbumRepositoryAdapter`, `AlbumRepositoryAdapter.kt`, `AlbumTest.kt`?**
  _High betweenness centrality (0.171) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 3 INFERRED edges - model-reasoned connections that need verification._
- **Should `MainActivity.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.08333333333333333 - nodes in this community are weakly interconnected._
- **Why does `AlbumsDatabase` connect `AlbumsDatabase` to `AlbumLocalDataSourceImplTest.kt`, `AlbumTest.kt`, `Album`?**
  _High betweenness centrality (0.045) - this node is a cross-community bridge._
- **Are the 6 inferred relationships involving `AlbumRepositoryAdapter` (e.g. with `.`observeAlbum emits Loading then Success or Error`()` and `.`refreshCatalog failure with empty cache returns failure`()`) actually correct?**
  _`AlbumRepositoryAdapter` has 6 INFERRED edges - model-reasoned connections that need verification._
- **Should `Album` be split into smaller, more focused modules?**
  _Cohesion score 0.08562367864693446 - nodes in this community are weakly interconnected._
- **Why does `AlbumDao` connect `AlbumDao` to `AlbumLocalDataSourceImpl`, `AlbumsDatabase`?**
  _High betweenness centrality (0.042) - this node is a cross-community bridge._