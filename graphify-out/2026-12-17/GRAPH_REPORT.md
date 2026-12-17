# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 33 files · ~13,566 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 39 file(s) not represented in the graph (top: .xml 19, .pro 9, (none) 4)
- WARNING: 39 of 85 files seen (46%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 142 nodes · 166 edges · 32 communities (2 shown, 30 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 4 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `2c0caa47`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Theme.kt
- ExampleInstrumentedTest.kt
- MainActivity.kt
- ExampleUnitTest.kt
- AlbumsUseCaseModule
- AlbumsDomainModule
- AlbumsDataModule
- AlbumsLocalModule
- AlbumsNetworkModule
- AlbumsPresenterModule
- Album
- AlbumLookupResultTest.kt
- AlbumTest.kt

## God Nodes (most connected - your core abstractions)
1. `Album` - 10 edges
2. `AlbumRepositoryPort` - 5 edges
3. `Greeting()` - 5 edges
4. `GreetingPreview()` - 5 edges
5. `AlbumLookupResult` - 4 edges
6. `CatalogRefreshResult` - 4 edges
7. `CatalogRefreshResultTest` - 4 edges
8. `ExampleInstrumentedTest` - 4 edges
9. `AlbumsUseCaseModule` - 4 edges
10. `AlbumsDomainModule` - 4 edges

## Surprising Connections (you probably didn't know these)
- `GreetingPreview()` --calls--> `AndroidRecruitmentTestAppTheme()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/MainActivity.kt → app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/ui/theme/Theme.kt
- `Found` --references--> `Album`  [EXTRACTED]
  domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/core/AlbumLookupResult.kt → domain/albums/model/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/model/Album.kt

## Import Cycles
- None detected.

## Communities (32 total, 30 thin omitted)

### Community 2 - "MainActivity.kt"
Cohesion: 0.14
Nodes (4): AppModule, Greeting(), GreetingPreview(), MainActivity

### Community 29 - "Album"
Cohesion: 0.13
Nodes (9): AlbumLookupResult, Failure, Found, NotFound, AlbumRepositoryPort, CatalogRefreshResult, Failure, Success (+1 more)

## Knowledge Gaps
- **4 isolated node(s):** `NotFound`, `Failure`, `Success`, `Failure`
  These have ≤1 connection - possible missing edges. (Counts symbols only; 51 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **30 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `Album` to `AlbumLookupResultTest.kt`, `AlbumTest.kt`?**
  _High betweenness centrality (0.052) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `NotFound`, `Failure`, `Success` to the rest of the system?**
  _4 weakly-connected nodes found - possible missing edges._
- **Should `MainActivity.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.14285714285714285 - nodes in this community are weakly interconnected._
- **Why does `AndroidRecruitmentTestAppTheme()` connect `Theme.kt` to `MainActivity.kt`?**
  _High betweenness centrality (0.023) - this node is a cross-community bridge._
- **Should `Album` be split into smaller, more focused modules?**
  _Cohesion score 0.13157894736842105 - nodes in this community are weakly interconnected._