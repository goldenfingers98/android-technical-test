# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 33 files · ~13,580 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 39 file(s) not represented in the graph (top: .xml 19, .pro 9, (none) 4)
- WARNING: 39 of 85 files seen (46%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 145 nodes · 166 edges · 34 communities (3 shown, 31 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 4 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `f33380fe`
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
- ResourceState
- AlbumLookupResultTest.kt
- Album

## God Nodes (most connected - your core abstractions)
1. `Album` - 8 edges
2. `ResourceState` - 6 edges
3. `AlbumRepositoryPort` - 5 edges
4. `Greeting()` - 5 edges
5. `GreetingPreview()` - 5 edges
6. `CatalogRefreshResult` - 4 edges
7. `CatalogRefreshResultTest` - 4 edges
8. `ExampleInstrumentedTest` - 4 edges
9. `AlbumsUseCaseModule` - 4 edges
10. `AlbumsDomainModule` - 4 edges

## Surprising Connections (you probably didn't know these)
- `GreetingPreview()` --calls--> `AndroidRecruitmentTestAppTheme()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/MainActivity.kt → app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/ui/theme/Theme.kt

## Import Cycles
- None detected.

## Communities (34 total, 31 thin omitted)

### Community 2 - "MainActivity.kt"
Cohesion: 0.14
Nodes (4): AppModule, Greeting(), GreetingPreview(), MainActivity

### Community 29 - "ResourceState"
Cohesion: 0.12
Nodes (9): AlbumRepositoryPort, CatalogRefreshResult, Failure, Success, Error, Loading, NotFound, ResourceState (+1 more)

### Community 31 - "Album"
Cohesion: 0.16
Nodes (3): ResourceStateTest, Album, AlbumTest

## Knowledge Gaps
- **3 isolated node(s):** `Success`, `Failure`, `Success`
  These have ≤1 connection - possible missing edges. (Counts symbols only; 56 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **31 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Album` connect `Album` to `ResourceState`?**
  _High betweenness centrality (0.046) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Album` (e.g. with `.albumDefaultsToNotFavoriteAndCanRepresentFavorite()` and `.albumIdentityUsesAlbumIdRatherThanGroupingId()`) actually correct?**
  _`Album` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Success`, `Failure`, `Success` to the rest of the system?**
  _3 weakly-connected nodes found - possible missing edges._
- **Should `MainActivity.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.14285714285714285 - nodes in this community are weakly interconnected._
- **Why does `AndroidRecruitmentTestAppTheme()` connect `Theme.kt` to `MainActivity.kt`?**
  _High betweenness centrality (0.023) - this node is a cross-community bridge._
- **Should `ResourceState` be split into smaller, more focused modules?**
  _Cohesion score 0.12280701754385964 - nodes in this community are weakly interconnected._