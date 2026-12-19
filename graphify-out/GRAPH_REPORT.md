# Graph Report - migrated  (2026-12-19)

## Corpus Check
- 103 files · ~30,764 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 44 file(s) not represented in the graph (top: .xml 22, .pro 11, (none) 4)
- WARNING: 44 of 163 files seen (27%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 908 nodes · 2001 edges · 87 communities (21 shown, 66 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 66 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `18ef9531`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- TrackDetailHeader.kt
- TrackRepositoryAdapter
- NavigationHost.kt
- TrackRemoteDataSourceImplTest.kt
- TrackListRow.kt
- TrackListContent.kt
- TrackLocalDataSourceImplTest.kt
- TrackListViewModel.kt
- TrackDetailViewModel.kt
- .createViewModel
- TrackingServiceImpl
- TrackServiceImpl
- FakeAlbumRepository
- AlbumFilter
- TrackServicePort
- TrackDetailContent.kt
- AlbumsTheme
- AnalyticsEvent
- AlbumChip.kt
- FavoriteTracksViewModel.kt
- ComponentScan
- TrackDao
- FavoriteHeart.kt
- TrackingModule.kt
- TrackLocalDataSource
- TrackDetailUiState
- TrackLocalDataSourceImpl.kt
- ExperimentalCoroutinesApi
- TrackRemoteDataSource
- Track
- .`initial paging flow observes only favorite tracks`
- MainDispatcherRule
- ResourceStateTest.kt
- TrackDetailPresenterMapper
- TrackListEventHandler
- EmptyContent.kt
- AlbumsDomainModule.kt
- TrackingDomainModule.kt
- AlbumsDataModule.kt
- AlbumRemoteModule.kt
- HttpClientModule.kt
- AlbumsPresenterModule.kt
- MainDispatcherRule
- TrackDetailEventHandler
- TrackRepositoryPort
- TrackListPresenterMapper
- TrackingServiceImplTest.kt

## God Nodes (most connected - your core abstractions)
1. `Track` - 89 edges
2. `AnalyticsEvent` - 30 edges
3. `TrackServiceImpl` - 30 edges
4. `ResourceState` - 27 edges
5. `TrackListViewModel` - 23 edges
6. `TrackRepositoryAdapter` - 21 edges
7. `FakeTrackLocalDataSource` - 20 edges
8. `TrackRepositoryPort` - 20 edges
9. `Navigator` - 20 edges
10. `AlbumsTheme()` - 20 edges

## Surprising Connections (you probably didn't know these)
- `NavigationHost()` --calls--> `EmptyContent()`  [INFERRED]
  app/src/main/java/fr/leboncoin/androidrecruitmenttestapp/navigation/NavigationHost.kt → presentation/ui-kit/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/ui/kit/state/EmptyContent.kt
- `TrackRepositoryAdapter` --implements--> `TrackRepositoryPort`  [EXTRACTED]
  infrastructure/albums/album-data/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/infrastructure/albums/data/repository/TrackRepositoryAdapter.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/TrackRepositoryPort.kt
- `FakeTrackingPort` --implements--> `TrackingPort`  [EXTRACTED]
  presentation/albums/presenter/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailViewModelTest.kt → domain/tracking/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/tracking/ports/spi/TrackingPort.kt
- `FakeTrackRepository` --implements--> `TrackRepositoryPort`  [EXTRACTED]
  presentation/albums/presenter/src/test/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/detail/TrackDetailViewModelTest.kt → domain/albums/core/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/domain/albums/ports/spi/TrackRepositoryPort.kt
- `TrackListViewModel` --references--> `RefreshTracksUseCase`  [EXTRACTED]
  presentation/albums/presenter/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/presenter/albums/list/TrackListViewModel.kt → application/albums/src/main/kotlin/fr/leboncoin/androidrecruitmenttestapp/application/albums/RefreshTracksUseCase.kt

## Import Cycles
- None detected.

## Communities (87 total, 66 thin omitted)

### Community 0 - "TrackDetailHeader.kt"
Cohesion: 0.14
Nodes (6): TrackThumbnail(), TrackThumbnailPreview(), TrackThumbnailUi, TrackDetailUi, TrackDetailHeader(), TrackDetailHeaderPreview()

### Community 1 - "TrackRepositoryAdapter"
Cohesion: 0.21
Nodes (4): TrackRepositoryAdapter, FakeTrackLocalDataSource, FakeTrackRemoteDataSource, TrackRepositoryAdapterTest

### Community 2 - "NavigationHost.kt"
Cohesion: 0.05
Nodes (8): NavigationHost(), NavigationModule, NavigatorImpl, TrackDetailDestination, TrackDetailScreen(), FavoriteTracksDestination, FavoriteTracksScreen(), Navigator

### Community 3 - "TrackRemoteDataSourceImplTest.kt"
Cohesion: 0.06
Nodes (7): TrackTest, TrackRemoteDataSourceImpl, TrackRemoteMapper, TrackResponseDto, TrackRemoteDataSourceImplTest, TrackRemoteMapperTest, provideHttpClient()

### Community 4 - "TrackListRow.kt"
Cohesion: 0.13
Nodes (7): TrackListItemUi, TrackChips(), TrackListRow(), TrackListRowEventHandler, TrackListRowPreview(), TrackListRowEventHandler, TrackRowBody()

### Community 5 - "TrackListContent.kt"
Cohesion: 0.06
Nodes (16): TrackListDestination, TrackListScreen(), AppendLoadingItem(), StaleBanner(), TrackList(), TrackListRowEventHandler, TrackListBody(), TrackListContent() (+8 more)

### Community 6 - "TrackLocalDataSourceImplTest.kt"
Cohesion: 0.08
Nodes (6): AlbumsLocalModule, AlbumsDatabase, CatalogMetadataDao, CatalogMetadataEntity, TrackLocalDataSourceImplTest, ContextWrapper

### Community 7 - "TrackListViewModel.kt"
Cohesion: 0.13
Nodes (3): TrackListViewModel, FavoriteUpdateFailed, TrackListEffect

### Community 9 - ".createViewModel"
Cohesion: 0.15
Nodes (4): FakeNavigator, FakeTrackingPort, FakeTrackRepository, TrackListViewModelTest

### Community 10 - "TrackingServiceImpl"
Cohesion: 0.26
Nodes (4): FakeTrackingPort, FakeTrackRepository, TrackUseCasesTest, TrackingServiceImpl

### Community 11 - "TrackServiceImpl"
Cohesion: 0.13
Nodes (8): TrackServiceImpl, FakeTrackRepository, TrackServiceImplTest, Error, Loading, NotFound, ResourceState, Success

### Community 12 - "FakeAlbumRepository"
Cohesion: 0.16
Nodes (3): FakeTrackingPort, FakeTrackRepository, TrackDetailViewModelTest

### Community 13 - "AlbumFilter"
Cohesion: 0.22
Nodes (10): Error, Idle, Loading, Refreshing, Stale, TrackListError, CatalogRefreshFailed, FavoriteUpdateFailed (+2 more)

### Community 14 - "TrackServicePort"
Cohesion: 0.09
Nodes (7): ObserveFavoriteTracksUseCase, ObserveTracksUseCase, ObserveTrackUseCase, RefreshTracksUseCase, SetTrackFavoriteUseCase, TrackServicePort, TrackingServicePort

### Community 15 - "TrackDetailContent.kt"
Cohesion: 0.27
Nodes (3): TrackDetailContent(), TrackDetailContentPreview(), TrackDetailEventHandler

### Community 16 - "AlbumsTheme"
Cohesion: 0.19
Nodes (3): CustomChip(), CustomChipPreview(), AlbumsTheme()

### Community 19 - "AlbumChip.kt"
Cohesion: 0.26
Nodes (4): AlbumChip(), AlbumChipPreview(), TrackIdChip(), TrackIdChipPreview()

### Community 25 - "TrackingModule.kt"
Cohesion: 0.11
Nodes (10): DebugLoggingTrackingAdapter, NoOpTrackingAdapter, TrackingModule, TrackingPort, AnalyticsEvent, CatalogRefreshed, CatalogViewed, FavoriteCatalogViewed (+2 more)

### Community 27 - "TrackDetailUiState"
Cohesion: 0.27
Nodes (8): Content, Error, Loading, NotFound, TrackDetailError, FavoriteUpdateFailed, LoadFailed, TrackDetailUiState

### Community 29 - "ExperimentalCoroutinesApi"
Cohesion: 0.33
Nodes (3): ErrorContent(), ErrorContentPreview(), ErrorContentUiState

### Community 32 - ".`initial paging flow observes only favorite tracks`"
Cohesion: 0.21
Nodes (3): FakeNavigator, FakeTrackingPort, FavoriteTracksViewModelTest

## Knowledge Gaps
- **12 isolated node(s):** `CatalogRefreshed`, `CatalogViewed`, `FavoriteCatalogViewed`, `FavoriteToggled`, `TrackSelected` (+7 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 188 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **66 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Track` connect `Track` to `TrackRepositoryAdapter`, `ResourceStateTest.kt`, `TrackRemoteDataSourceImplTest.kt`, `TrackDetailPresenterMapper`, `TrackLocalDataSourceImplTest.kt`, `.createViewModel`, `TrackingServiceImpl`, `TrackServiceImpl`, `FakeAlbumRepository`, `TrackServicePort`, `TrackRepositoryAdapter.kt`, `TrackRepositoryPort`, `TrackListViewModelTest.kt`, `TrackListPresenterMapper`, `TrackLocalDataSource`, `TrackLocalDataSourceImpl.kt`, `TrackRemoteDataSource`?**
  _High betweenness centrality (0.282) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Track` (e.g. with `.`track defaults to not favorite and can represent favorite`()` and `.`track identity uses id rather than albumId`()`) actually correct?**
  _`Track` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CatalogRefreshed`, `CatalogViewed`, `FavoriteCatalogViewed` to the rest of the system?**
  _12 weakly-connected nodes found - possible missing edges._
- **Should `TrackDetailHeader.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.13756613756613756 - nodes in this community are weakly interconnected._
- **Why does `Navigator` connect `NavigationHost.kt` to `.`initial paging flow observes only favorite tracks``, `TrackListViewModel.kt`, `.createViewModel`, `FavoriteTracksViewModel.kt`, `TrackListViewModelTest.kt`?**
  _High betweenness centrality (0.094) - this node is a cross-community bridge._
- **Should `NavigationHost.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.05310734463276836 - nodes in this community are weakly interconnected._
- **Why does `TrackListFilter` connect `TrackListContent.kt` to `TrackListEventHandler`, `TrackListViewModel.kt`, `.createViewModel`, `AlbumFilter`, `FavoriteTracksViewModel.kt`, `TrackListViewModelTest.kt`?**
  _High betweenness centrality (0.052) - this node is a cross-community bridge._