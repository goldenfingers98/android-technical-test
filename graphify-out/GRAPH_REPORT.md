# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 52 files · ~15,822 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 39 file(s) not represented in the graph (top: .xml 19, .pro 9, (none) 4)
- WARNING: 39 of 104 files seen (38%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 307 nodes · 486 edges · 57 communities (4 shown, 53 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 9 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `09b49766`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- AlbumDao
- ExampleInstrumentedTest.kt
- MainActivity.kt
- ExampleUnitTest.kt
- Album
- AlbumRemoteDataSourceImplTest.kt
- AlbumDataSource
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
- AlbumRepositoryPort.kt

## God Nodes (most connected - your core abstractions)
1. `Album` - 29 edges
2. `AlbumDao` - 17 edges
3. `AlbumLocalDataSourceImpl` - 15 edges
4. `AlbumsDatabase` - 15 edges
5. `AlbumEntity` - 15 edges
6. `AlbumResponseDto` - 13 edges
7. `AlbumLocalDataSourceImplTest` - 12 edges
8. `AlbumRemoteMapper` - 11 edges
9. `AlbumLocalDataSource` - 10 edges
10. `CatalogMetadataDao` - 10 edges

## Surprising Connections (you probably didn't know these)
- `AlbumRemoteMapperTest` --calls--> `AlbumRemoteMapper`  [INFERRED]
  infrastructure/albums/album-remote-datasource/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/remote/mapper/AlbumRemoteMapperTest.kt → infrastructure/albums/album-remote-datasource/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/remote/mapper/AlbumRemoteMapper.kt
- `AlbumLocalDataSource` --implements--> `AlbumDataSource`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/datasource/local/AlbumLocalDataSource.kt → infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/datasource/AlbumDataSource.kt
- `AlbumLocalDataSourceImpl` --references--> `AlbumDao`  [EXTRACTED]
  infrastructure/albums/album-local-datasource/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/local/datasource/AlbumLocalDataSourceImpl.kt → infrastructure/albums/album-local-datasource/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/local/db/dao/AlbumDao.kt
- `AlbumLocalDataSourceImpl` --references--> `CatalogMetadataDao`  [EXTRACTED]
  infrastructure/albums/album-local-datasource/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/local/datasource/AlbumLocalDataSourceImpl.kt → infrastructure/albums/album-local-datasource/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/local/db/dao/CatalogMetadataDao.kt
- `AlbumLocalDataSourceImplTest` --references--> `AlbumLocalDataSourceImpl`  [EXTRACTED]
  infrastructure/albums/album-local-datasource/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/local/datasource/AlbumLocalDataSourceImplTest.kt → infrastructure/albums/album-local-datasource/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/local/datasource/AlbumLocalDataSourceImpl.kt

## Import Cycles
- None detected.

## Communities (57 total, 53 thin omitted)

### Community 2 - "MainActivity.kt"
Cohesion: 0.08
Nodes (5): AppModule, Greeting(), GreetingPreview(), MainActivity, AndroidRecruitmentTestAppTheme()

### Community 15 - "Album"
Cohesion: 0.10
Nodes (5): Album, AlbumLocalDataSource, AlbumLocalDataSourceImpl, AlbumEntity, AlbumLocalMapper

### Community 16 - "AlbumRemoteDataSourceImplTest.kt"
Cohesion: 0.09
Nodes (4): AlbumRemoteDataSourceImpl, AlbumRemoteMapper, AlbumRemoteDataSourceImplTest, provideHttpClient()

### Community 36 - "AlbumsDatabase"
Cohesion: 0.12
Nodes (4): AlbumsLocalModule, AlbumsDatabase, CatalogMetadataDao, CatalogMetadataEntity

## Knowledge Gaps
- **53 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `Album` to `AlbumLocalDataSourceImplTest.kt`, `AlbumRemoteDataSourceImplTest.kt`, `AlbumDataSource`, `AlbumRepositoryPort.kt`, `AlbumResponseDto`, `AlbumTest.kt`?**
  _High betweenness centrality (0.147) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 3 INFERRED edges - model-reasoned connections that need verification._
- **Should `MainActivity.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.08333333333333333 - nodes in this community are weakly interconnected._
- **Why does `AlbumsDatabase` connect `AlbumsDatabase` to `AlbumLocalDataSourceImplTest.kt`, `Album`?**
  _High betweenness centrality (0.053) - this node is a cross-community bridge._
- **Should `Album` be split into smaller, more focused modules?**
  _Cohesion score 0.10476190476190476 - nodes in this community are weakly interconnected._
- **Why does `AlbumEntity` connect `Album` to `AlbumDao`, `AlbumsDatabase`?**
  _High betweenness centrality (0.043) - this node is a cross-community bridge._
- **Should `AlbumRemoteDataSourceImplTest.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.08858858858858859 - nodes in this community are weakly interconnected._