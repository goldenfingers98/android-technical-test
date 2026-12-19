# Graph Report - migrated (2026-12-19)

## Corpus Check

- 102 files · ~31,633 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file(s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 163 files seen (27%) have no supported extractor and are missing from this graph
  entirely. It may look complete while representing only part of the codebase.

## Summary

- 857 nodes · 1902 edges · 68 communities (18 shown, 50 thin omitted)
- Extraction: 99% EXTRACTED · 1% INFERRED · 0% AMBIGUOUS · INFERRED: 27 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness

- Built from commit: `4c986b47`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)

- AnalyticsEvent
- TrackRepositoryAdapter
- MainActivity.kt
- TrackRemoteDataSourceImplTest.kt
- Application
- TrackListContent.kt
- TrackLocalDataSourceImplTest.kt
- gradlew
- TrackDetailViewModel.kt
- FakeAlbumRepository
- .createViewModel
- TrackListViewModelTest.kt
- AlbumFilter
- NavigatorImpl.kt
- TrackDetailScreen.kt
- TrackDetailContent.kt
- TrackDetailUiState
- AnalyticsEvent
- TrackDetailHeader.kt
- TrackThumbnail.kt
- TrackDetailUiState
- ComponentScan
- ComponentScan
- TrackListEventHandler
- FavoriteHeart.kt
- Track
- Chip.kt
- TrackListScreen.kt
- FavoriteTracksViewModel.kt
- ExperimentalCoroutinesApi
- FavoriteTracksScreen.kt
- TrackListEventHandler
- Navigator
- LoadingContent.kt
- NavigationModule.kt
- TrackIdChip.kt
- TracksUseCaseModule.kt
- AlbumRemoteModule.kt
- AlbumsDomainModule.kt
- EmptyContent.kt
- TrackingDomainModule.kt
- AlbumsDataModule.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumsPresenterModule.kt
- FakeNavigator
- TrackDetailEventHandler

## God Nodes (most connected - your core abstractions)

1. `Track` - 83 edges
2. `AlbumsTheme()` - 28 edges
3. `TrackServiceImpl` - 27 edges
4. `ResourceState` - 27 edges
5. `AnalyticsEvent` - 26 edges
6. `TrackListViewModel` - 23 edges
7. `TrackRepositoryAdapter` - 21 edges
8. `FakeTrackLocalDataSource` - 20 edges
9. `FakeTrackRepository` - 19 edges
10. `TrackRepositoryPort` - 18 edges

## Surprising Connections (you probably didn't know these)

- `NavigationHost()` --calls--> `TrackDetailScreen()`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt →
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailScreen.kt
- `NavigationHost()` --calls--> `FavoriteTracksScreen()`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt →
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/favorites/FavoriteTracksScreen.kt
- `NavigationHost()` --calls--> `TrackListScreen()`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt →
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListScreen.kt
- `NavigationHost()` --references--> `Navigator`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt →
  presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/navigation/Navigator.kt
- `NavigationHost()` --calls--> `EmptyContent()`  [EXTRACTED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt →
  presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt

## Import Cycles
- None detected.

## Communities (68 total, 50 thin omitted)

### Community 0 - "AnalyticsEvent"
Cohesion: 0.06
Nodes (20): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule, ObserveTracksUseCase,
ObserveTrackUseCase, RefreshTracksUseCase, FakeTrackingPort, FakeTrackRepository (+12 more)

### Community 1 - "TrackRepositoryAdapter"
Cohesion: 0.13
Nodes (4): TrackRepositoryAdapter, FakeTrackLocalDataSource, FakeTrackRemoteDataSource,
TrackRepositoryAdapterTest

### Community 3 - "TrackRemoteDataSourceImplTest.kt"

Cohesion: 0.08
Nodes (5): TrackRemoteMapper, TrackResponseDto, TrackRemoteDataSourceImplTest,
TrackRemoteMapperTest, provideHttpClient ()

### Community 4 - "Application"

Cohesion: 0.13
Nodes (7): TrackListItemUi, TrackChips (), TrackListRow (), TrackListRowEventHandler,
TrackListRowPreview (), TrackListRowEventHandler, TrackRowBody ()

### Community 5 - "TrackListContent.kt"
Cohesion: 0.16
Nodes (7): AlbumFilterChips (), AppendLoadingItem (), StaleBanner (), TrackList (), TrackListBody
(), TrackListContent (), TrackListContentPreview ()

### Community 6 - "TrackLocalDataSourceImplTest.kt"

Cohesion: 0.05
Nodes (9): AlbumsLocalModule, AlbumsDatabase, CatalogMetadataDao, TrackDao, CatalogMetadataEntity,
TrackEntity, TrackLocalMapper, TrackLocalDataSourceImplTest (+1 more)

### Community 7 - "gradlew"
Cohesion: 0.13
Nodes (3): TrackListViewModel, FavoriteUpdateFailed, TrackListEffect

### Community 9 - "FakeAlbumRepository"

Cohesion: 0.16
Nodes (3): FakeAlbumRepository, FakeTrackingPort, TrackDetailViewModelTest

### Community 10 - ".createViewModel"
Cohesion: 0.19
Nodes (3): FakeAlbumRepository, FakeTrackingPort, TrackListViewModelTest

### Community 11 - "TrackListViewModelTest.kt"

Cohesion: 0.06
Nodes (11): TrackRepositoryPort, TrackServiceImpl, FakeTrackRepository, TrackServiceImplTest,
TrackTest, Error, Loading, NotFound (+3 more)

### Community 12 - "AlbumFilter"
Cohesion: 0.18
Nodes (7): TracksFilter, All, Favorites, TrackListPresenterMapper, AlbumFilter, All, Favorites

### Community 15 - "TrackDetailContent.kt"
Cohesion: 0.24
Nodes (3): TrackDetailContent (), TrackDetailContentPreview (), TrackDetailEventHandler

### Community 18 - "TrackDetailHeader.kt"

Cohesion: 0.19
Nodes (4): TrackDetailPresenterMapper, TrackDetailUi, TrackDetailHeader (), TrackDetailHeaderPreview
()

### Community 19 - "TrackThumbnail.kt"
Cohesion: 0.26
Nodes (3): TrackThumbnail (), TrackThumbnailPreview (), TrackThumbnailUi

### Community 20 - "TrackDetailUiState"

Cohesion: 0.27
Nodes (8): Content, Error, Loading, NotFound, TrackDetailError, FavoriteUpdateFailed, LoadFailed,
TrackDetailUiState

### Community 21 - "ComponentScan"

Cohesion: 0.20
Nodes (10): Error, Idle, Loading, Refreshing, Stale, TrackListError, CatalogRefreshFailed,
FavoriteUpdateFailed (+2 more)

### Community 25 - "Track"

Cohesion: 0.06
Nodes (7): ResourceStateTest, Track, TrackLocalDataSource, TrackRemoteDataSource, TrackDataSource,
TrackLocalDataSourceImpl, TrackRemoteDataSourceImpl

### Community 29 - "ExperimentalCoroutinesApi"
Cohesion: 0.38
Nodes (3): ErrorContent (), ErrorContentPreview (), ErrorContentUiState

## Knowledge Gaps

- **13 isolated node (s):** `All`, `Favorites`, `Success`, `CatalogViewed`, `CatalogRefreshed` (+8
  more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 171 node (s) total have
  ≤1 connection when file, concept and rationale nodes are included.)
- **50 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated
  nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `AnalyticsEvent`, `TrackRepositoryAdapter`,
  `TrackRemoteDataSourceImplTest.kt`, `TrackLocalDataSourceImplTest.kt`, `FakeAlbumRepository`,
  `.createViewModel`, `TrackListViewModelTest.kt`, `AlbumFilter`, `TrackDetailHeader.kt`?**
  _High betweenness centrality (0.283) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `All`, `Favorites`, `Success` to the rest of the system?**
  _13 weakly-connected nodes found - possible missing edges._
- **Should `AnalyticsEvent` be split into smaller, more focused modules?**
  _Cohesion score 0.058823529411764705 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `Navigator` to `MainActivity.kt`, `NavigationModule.kt`, `gradlew`,
  `TrackListViewModelTest.kt`, `NavigatorImpl.kt`, `FakeNavigator`, `FavoriteTracksViewModel.kt`?**
  _High betweenness centrality (0.085) - this node is a cross-community bridge._
- **Should `TrackRepositoryAdapter` be split into smaller, more focused modules?**
  _Cohesion score 0.13205128205128205 - nodes in this community are weakly interconnected._
- **Why does `AlbumFilter` connect `AlbumFilter` to `TrackListContent.kt`, `gradlew`,
  `.createViewModel`, `TrackListViewModelTest.kt`, `NavigatorImpl.kt`, `ComponentScan`,
  `TrackListEventHandler`, `TrackListScreen.kt`, `FavoriteTracksViewModel.kt`,
  `TrackListEventHandler`?**
  _High betweenness centrality (0.063) - this node is a cross-community bridge._