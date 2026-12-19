# Graph Report - migrated (2026-12-19)

## Corpus Check

- 102 files · ~30,298 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file (s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 162 files seen (27%) have no supported extractor and are missing from this graph
  entirely. It may look complete while representing only part of the codebase.

## Summary

- 866 nodes · 1902 edges · 67 communities (20 shown, 47 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 40 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness

- Built from commit: `8d384a23`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)

- AnalyticsEvent
- TrackRepositoryAdapter
- NavigationHost.kt
- TrackRemoteDataSourceImplTest.kt
- Application
- TrackListContent.kt
- TrackLocalDataSourceImplTest.kt
- gradlew
- TrackDetailViewModel.kt
- TrackServicePort
- .createViewModel
- TrackListViewModelTest.kt
- AlbumFilter
- TrackDetailContent.kt
- AlbumsTheme
- AnalyticsEvent
- TrackDetailUi
- TrackThumbnail.kt
- TrackDetailUiState
- ComponentScan
- ComponentScan
- TrackListEventHandler
- FavoriteHeart.kt
- Track
- TrackListScreen.kt
- FavoriteTracksViewModel.kt
- ExperimentalCoroutinesApi
- TrackListEventHandler
- LoadingContent.kt
- TrackIdChip.kt
- TracksUseCaseModule.kt
- AlbumsDomainModule.kt
- EmptyContent.kt
- TrackingDomainModule.kt
- AlbumsDataModule.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumsPresenterModule.kt
- TrackDetailEventHandler

## God Nodes (most connected - your core abstractions)

1. `Track` - 82 edges
2. `AlbumsTheme()` - 28 edges
3. `TrackServiceImpl` - 27 edges
4. `ResourceState` - 26 edges
5. `AnalyticsEvent` - 25 edges
6. `TrackListViewModel` - 23 edges
7. `TrackRepositoryAdapter` - 21 edges
8. `FakeTrackLocalDataSource` - 20 edges
9. `FakeTrackRepository` - 19 edges
10. `TrackRepositoryPort` - 18 edges

## Surprising Connections (you probably didn't know these)

- `FakeTrackRepository` --implements--> `TrackRepositoryPort`  [EXTRACTED]
  application/albums/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/TrackUseCasesTest.kt →
  domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/TrackRepositoryPort.kt
- `SetTrackFavoriteUseCase` --references--> `TrackServicePort`  [EXTRACTED]
  application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/SetTrackFavoriteUseCase.kt →
  domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/api/TrackServicePort.kt
- `TrackRepositoryAdapter` --implements--> `TrackRepositoryPort`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/repository/TrackRepositoryAdapter.kt →
  domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/TrackRepositoryPort.kt
- `FakeAlbumRepository` --implements--> `TrackRepositoryPort`  [EXTRACTED]
  presentation/albums/presenter/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailViewModelTest.kt →
  domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/TrackRepositoryPort.kt
- `FakeAlbumRepository` --implements--> `TrackRepositoryPort`  [EXTRACTED]
  presentation/albums/presenter/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListViewModelTest.kt →
  domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/TrackRepositoryPort.kt

## Import Cycles
- None detected.

## Communities (67 total, 47 thin omitted)

### Community 0 - "AnalyticsEvent"
Cohesion: 0.05
Nodes (16): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule, FakeTrackingPort,
FakeTrackRepository, TrackUseCasesTest, TrackingPort, TrackingServiceImpl (+8 more)

### Community 1 - "TrackRepositoryAdapter"

Cohesion: 0.13
Nodes (4): TrackRepositoryAdapter, FakeTrackLocalDataSource, FakeTrackRemoteDataSource,
TrackRepositoryAdapterTest

### Community 2 - "NavigationHost.kt"

Cohesion: 0.06
Nodes (8): NavigationHost (), NavigationModule, NavigatorImpl, TrackDetailDestination,
TrackDetailScreen (), FavoriteTracksDestination, FavoriteTracksScreen (), Navigator

### Community 3 - "TrackRemoteDataSourceImplTest.kt"
Cohesion: 0.07
Nodes (6): TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto,
TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient ()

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

### Community 9 - "TrackServicePort"
Cohesion: 0.11
Nodes (5): ObserveTracksUseCase, ObserveTrackUseCase, RefreshTracksUseCase, TrackServicePort,
TrackingServicePort

### Community 10 - ".createViewModel"

Cohesion: 0.15
Nodes (4): FakeAlbumRepository, FakeNavigator, FakeTrackingPort, TrackListViewModelTest

### Community 11 - "TrackListViewModelTest.kt"

Cohesion: 0.10
Nodes (9): TrackRepositoryPort, TrackServiceImpl, FakeTrackRepository, TrackServiceImplTest, Error,
Loading, NotFound, ResourceState (+1 more)

### Community 12 - "AlbumFilter"
Cohesion: 0.18
Nodes (7): TracksFilter, All, Favorites, TrackListPresenterMapper, AlbumFilter, All, Favorites

### Community 15 - "TrackDetailContent.kt"

Cohesion: 0.22
Nodes (3): TrackDetailContent (), TrackDetailContentPreview (), TrackDetailEventHandler

### Community 16 - "AlbumsTheme"

Cohesion: 0.16
Nodes (5): AlbumChip (), AlbumChipPreview (), CustomChip (), CustomChipPreview (), AlbumsTheme ()

### Community 18 - "TrackDetailUi"

Cohesion: 0.36
Nodes (3): TrackDetailUi, TrackDetailHeader (), TrackDetailHeaderPreview ()

### Community 19 - "TrackThumbnail.kt"
Cohesion: 0.19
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

Cohesion: 0.05
Nodes (11): ResourceStateTest, Track, TrackTest, TrackLocalDataSource, TrackRemoteDataSource,
TrackDataSource, TrackLocalDataSourceImpl, TrackDetailPresenterMapper (+3 more)

### Community 29 - "ExperimentalCoroutinesApi"
Cohesion: 0.38
Nodes (3): ErrorContent (), ErrorContentPreview (), ErrorContentUiState

## Knowledge Gaps

- **13 isolated node (s):** `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled`, `TrackSelected`,
  `Success` (+8 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 176 node (s) total have
  ≤1 connection when file, concept and rationale nodes are included.)
- **47 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated
  nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `AnalyticsEvent`, `TrackRepositoryAdapter`,
  `TrackRemoteDataSourceImplTest.kt`, `TrackLocalDataSourceImplTest.kt`, `TrackServicePort`,
  `.createViewModel`, `TrackListViewModelTest.kt`, `AlbumFilter`?**
  _High betweenness centrality (0.266) - this node is a cross-community bridge._
- **Are the 3 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite
  and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually
  correct?**
  _`Track` has 3 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CatalogRefreshed`, `CatalogViewed`, `FavoriteToggled` to the rest of the
  system?**
  _13 weakly-connected nodes found - possible missing edges._
- **Should `AnalyticsEvent` be split into smaller, more focused modules?**
  _Cohesion score 0.050286058416139714 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `NavigationHost.kt` to `AnalyticsEvent`, `.createViewModel`,
  `FavoriteTracksViewModel.kt`, `gradlew`?**
  _High betweenness centrality (0.080) - this node is a cross-community bridge._
- **Should `TrackRepositoryAdapter` be split into smaller, more focused modules?**
  _Cohesion score 0.13205128205128205 - nodes in this community are weakly interconnected._
- **Why does `AlbumFilter` connect `AlbumFilter` to `AnalyticsEvent`, `TrackListContent.kt`,
  `gradlew`, `.createViewModel`, `ComponentScan`, `TrackListEventHandler`, `TrackListScreen.kt`,
  `FavoriteTracksViewModel.kt`, `TrackListEventHandler`?**
  _High betweenness centrality (0.069) - this node is a cross-community bridge._