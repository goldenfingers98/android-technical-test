# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 41 files · ~2,991 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 39 file(s) not represented in the graph (top: .xml 19, .pro 9, (none) 4)
- WARNING: 39 of 91 files seen (43%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 185 nodes · 212 edges · 53 communities (3 shown, 50 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 4 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `0090e75b`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Theme.kt
- ExampleInstrumentedTest.kt
- MainActivity.kt
- ExampleUnitTest.kt
- Album
- HttpClientProvider.kt
- AlbumDataSource
- AlbumsUseCaseModule
- AlbumsPresenterModule
- AlbumRepositoryPort.kt
- Album
- AlbumsDomainModule.kt
- AlbumsDataModule.kt
- AlbumsLocalModule.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt

## God Nodes (most connected - your core abstractions)
1. `Album` - 15 edges
2. `AlbumDataSource` - 6 edges
3. `AlbumRemoteDataSourceImpl` - 6 edges
4. `AlbumRemoteMapper` - 6 edges
5. `AlbumResponseDto` - 6 edges
6. `AlbumRepositoryPort` - 5 edges
7. `Greeting()` - 5 edges
8. `GreetingPreview()` - 5 edges
9. `AlbumsDomainModule` - 4 edges
10. `AlbumsDataModule` - 4 edges

## Surprising Connections (you probably didn't know these)
- `GreetingPreview()` --calls--> `AndroidRecruitmentTestAppTheme()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/MainActivity.kt → app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/ui/theme/Theme.kt
- `AlbumLocalDataSource` --implements--> `AlbumDataSource`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/datasource/local/AlbumLocalDataSource.kt → infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/datasource/AlbumDataSource.kt
- `AlbumRemoteDataSourceImpl` --implements--> `AlbumRemoteDataSource`  [EXTRACTED]
  infrastructure/albums/album-remote-datasource/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/remote/datasource/AlbumRemoteDataSourceImpl.kt → infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/datasource/remote/AlbumRemoteDataSource.kt
- `AlbumRemoteDataSource` --implements--> `AlbumDataSource`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/datasource/remote/AlbumRemoteDataSource.kt → infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/datasource/AlbumDataSource.kt
- `AlbumRemoteDataSourceImpl` --references--> `AlbumRemoteMapper`  [EXTRACTED]
  infrastructure/albums/album-remote-datasource/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/remote/datasource/AlbumRemoteDataSourceImpl.kt → infrastructure/albums/album-remote-datasource/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/remote/mapper/AlbumRemoteMapper.kt

## Import Cycles
- None detected.

## Communities (53 total, 50 thin omitted)

### Community 2 - "MainActivity.kt"
Cohesion: 0.14
Nodes (4): AppModule, Greeting(), GreetingPreview(), MainActivity

### Community 15 - "Album"
Cohesion: 0.19
Nodes (4): Album, AlbumRemoteDataSourceImpl, AlbumRemoteMapper, AlbumResponseDto

### Community 17 - "AlbumDataSource"
Cohesion: 0.33
Nodes (3): AlbumDataSource, AlbumLocalDataSource, AlbumRemoteDataSource

## Knowledge Gaps
- **50 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `Album` to `AlbumDataSource`, `AlbumRepositoryPort.kt`, `Album`?**
  _High betweenness centrality (0.055) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 2 INFERRED edges - model-reasoned connections that need verification._
- **Should `MainActivity.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.14285714285714285 - nodes in this community are weakly interconnected._
- **Why does `AndroidRecruitmentTestAppTheme()` connect `Theme.kt` to `MainActivity.kt`?**
  _High betweenness centrality (0.014) - this node is a cross-community bridge._
- **Why does `GreetingPreview()` connect `MainActivity.kt` to `Theme.kt`?**
  _High betweenness centrality (0.011) - this node is a cross-community bridge._