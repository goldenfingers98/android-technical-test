# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 43 files · ~14,535 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 39 file(s) not represented in the graph (top: .xml 19, .pro 9, (none) 4)
- WARNING: 39 of 95 files seen (41%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 213 nodes · 274 edges · 53 communities (4 shown, 49 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 8 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `394375be`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Theme.kt
- ExampleInstrumentedTest.kt
- MainActivity.kt
- ExampleUnitTest.kt
- Album
- AlbumRemoteDataSourceImplTest.kt
- AlbumDataSource
- AlbumsUseCaseModule
- AlbumsPresenterModule
- AlbumResponseDto
- Album
- AlbumsDomainModule.kt
- AlbumsDataModule.kt
- AlbumsLocalModule.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt

## God Nodes (most connected - your core abstractions)
1. `Album` - 15 edges
2. `AlbumResponseDto` - 13 edges
3. `AlbumRemoteMapper` - 11 edges
4. `AlbumRemoteDataSourceImpl` - 9 edges
5. `AlbumRemoteMapperTest` - 8 edges
6. `AlbumDataSource` - 6 edges
7. `AlbumRemoteDataSourceImplTest` - 5 edges
8. `AlbumRepositoryPort` - 5 edges
9. `Greeting()` - 5 edges
10. `GreetingPreview()` - 5 edges

## Surprising Connections (you probably didn't know these)
- `AlbumRemoteMapperTest` --calls--> `AlbumRemoteMapper`  [INFERRED]
  infrastructure/albums/album-remote-datasource/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/remote/mapper/AlbumRemoteMapperTest.kt → infrastructure/albums/album-remote-datasource/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/remote/mapper/AlbumRemoteMapper.kt
- `GreetingPreview()` --calls--> `AndroidRecruitmentTestAppTheme()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/MainActivity.kt → app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/ui/theme/Theme.kt
- `AlbumRemoteDataSourceImpl` --implements--> `AlbumRemoteDataSource`  [EXTRACTED]
  infrastructure/albums/album-remote-datasource/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/remote/datasource/AlbumRemoteDataSourceImpl.kt → infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/datasource/remote/AlbumRemoteDataSource.kt
- `AlbumLocalDataSource` --implements--> `AlbumDataSource`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/datasource/local/AlbumLocalDataSource.kt → infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/datasource/AlbumDataSource.kt
- `AlbumRemoteDataSourceImpl` --references--> `AlbumRemoteMapper`  [EXTRACTED]
  infrastructure/albums/album-remote-datasource/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/remote/datasource/AlbumRemoteDataSourceImpl.kt → infrastructure/albums/album-remote-datasource/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/remote/mapper/AlbumRemoteMapper.kt

## Import Cycles
- None detected.

## Communities (53 total, 49 thin omitted)

### Community 2 - "MainActivity.kt"
Cohesion: 0.14
Nodes (4): AppModule, Greeting(), GreetingPreview(), MainActivity

### Community 15 - "Album"
Cohesion: 0.22
Nodes (3): AlbumRemoteDataSourceImpl, AlbumRemoteMapper, AlbumRemoteDataSourceImplTest

### Community 17 - "AlbumDataSource"
Cohesion: 0.33
Nodes (3): AlbumDataSource, AlbumLocalDataSource, AlbumRemoteDataSource

### Community 31 - "Album"
Cohesion: 0.11
Nodes (4): AlbumRepositoryPort, ResourceStateTest, Album, AlbumTest

## Knowledge Gaps
- **49 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `Album` to `AlbumDataSource`, `Album`?**
  _High betweenness centrality (0.069) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 2 INFERRED edges - model-reasoned connections that need verification._
- **Should `MainActivity.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.14285714285714285 - nodes in this community are weakly interconnected._
- **Why does `AlbumRemoteMapper` connect `Album` to `AlbumRemoteDataSourceImplTest.kt`, `AlbumResponseDto`, `Album`?**
  _High betweenness centrality (0.053) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `AlbumRemoteDataSourceImpl` (e.g. with `.`fetchAlbums fails when DTO contains blank required field`()` and `.`fetchAlbums propagates HTTP error when response is not successful`()`) actually correct?**
  _`AlbumRemoteDataSourceImpl` has 3 INFERRED edges - model-reasoned connections that need verification._
- **Should `AlbumRemoteDataSourceImplTest.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.10822510822510822 - nodes in this community are weakly interconnected._
- **Why does `AlbumResponseDto` connect `AlbumResponseDto` to `Album`, `Album`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._