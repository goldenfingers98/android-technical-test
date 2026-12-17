# Graph Report - migrated  (2026-12-17)

## Corpus Check
- 19 files · ~13,059 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 38 file(s) not represented in the graph (top: .xml 19, .pro 9, (none) 3)
- WARNING: 38 of 70 files seen (54%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 62 nodes · 62 edges · 21 communities (0 shown, 21 thin omitted)
- Extraction: 100% EXTRACTED · 0% INFERRED · 0% AMBIGUOUS
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `e70174fd`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Theme.kt
- ExampleInstrumentedTest.kt
- Greeting
- .onCreate
- ExampleUnitTest.kt

## God Nodes (most connected - your core abstractions)
1. `AndroidRecruitmentTestAppTheme()` - 5 edges
2. `Greeting()` - 5 edges
3. `GreetingPreview()` - 5 edges
4. `ExampleInstrumentedTest` - 4 edges
5. `MainActivity` - 3 edges
6. `ExampleUnitTest` - 2 edges

## Surprising Connections (you probably didn't know these)
- `GreetingPreview()` --calls--> `AndroidRecruitmentTestAppTheme()`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/MainActivity.kt → app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/ui/theme/Theme.kt

## Import Cycles
- None detected.

## Communities (21 total, 21 thin omitted)

## Knowledge Gaps
- **21 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `AndroidRecruitmentTestAppTheme()` connect `Theme.kt` to `MainActivity.kt`, `Greeting`, `.onCreate`?**
  _High betweenness centrality (0.098) - this node is a cross-community bridge._
- **Why does `GreetingPreview()` connect `Greeting` to `Theme.kt`, `MainActivity.kt`?**
  _High betweenness centrality (0.009) - this node is a cross-community bridge._
- **Why does `Greeting()` connect `Greeting` to `MainActivity.kt`, `.onCreate`?**
  _High betweenness centrality (0.003) - this node is a cross-community bridge._