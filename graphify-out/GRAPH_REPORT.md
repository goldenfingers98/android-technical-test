# Graph Report - migrated  (2026-12-17)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 53 nodes · 62 edges · 12 communities (0 shown, 12 thin omitted)
- Extraction: 100% EXTRACTED · 0% INFERRED · 0% AMBIGUOUS
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `4bdb9871`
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

## Communities (12 total, 12 thin omitted)

## Knowledge Gaps
- **12 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `AndroidRecruitmentTestAppTheme()` connect `Theme.kt` to `MainActivity.kt`, `Greeting`, `.onCreate`?**
  _High betweenness centrality (0.135) - this node is a cross-community bridge._
- **Why does `GreetingPreview()` connect `Greeting` to `Theme.kt`, `MainActivity.kt`?**
  _High betweenness centrality (0.013) - this node is a cross-community bridge._
- **Why does `Greeting()` connect `Greeting` to `MainActivity.kt`, `.onCreate`?**
  _High betweenness centrality (0.004) - this node is a cross-community bridge._