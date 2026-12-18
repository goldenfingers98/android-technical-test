# Albums App Agent Guide

## Project overview

This repository contains a professional-grade native Android albums application migrated from the Leboncoin Android technical test.

It is **not a KMP app**. It uses Kotlin, Jetpack Compose, Material 3, Koin with the Koin compiler plugin, Ktor, Room, androidx.paging, Navigation 3, and adaptive list-detail layouts.

The app loads an album catalog from:

`https://leboncoin.github.io/android-technical-test/technical-test.json`

The app is offline-first: Room is the UI source of truth, catalog data persists across process death, and favorites persist locally.

Use the vocabulary consistently:

- **Album ID**: `id` (displayed as `Album ID: <id>`)
- **Album Grouping ID**: `albumId` (displayed as `Album #<albumGroupingId>`)
- Never call an album item a "track"; refer to it as an album item.

## Architecture rules

The repository follows Hexagonal Architecture with feature-oriented modules.

```text
domain/
  albums/model
  albums/core
application/
  albums
infrastructure/
  albums/network
  albums/local
  albums/data
presentation/
  ui-kit
  albums/
    presenter
    ui
app/
```

Package convention:

```text
fr.leboncoin.androidrecruitmenttestapp.domain...
fr.leboncoin.androidrecruitmenttestapp.application...
fr.leboncoin.androidrecruitmenttestapp.infrastructure...
fr.leboncoin.androidrecruitmenttestapp.presenter...
fr.leboncoin.androidrecruitmenttestapp.ui...
```

Allowed dependency direction:

```text
app -> presentation/application/infrastructure
presentation:albums:presenter -> presentation:albums:ui + application + domain
presentation:albums:ui -> presentation:ui-kit
presentation:ui-kit -> (shared UI dependencies only)
application -> domain
infrastructure -> domain
domain -> nothing outside domain
```

Rules:

- Domain models, ports, and services must not import Android, Compose, Room, Ktor, or Navigation.
- Infrastructure implements domain ports.
- Presentation must not import DTOs, entities, DAOs, Ktor clients, or Room classes.
- `:presentation:albums:presenter` owns ViewModels and stateful `Screen` composables that collect them; it depends on the stateless `:presentation:albums:ui` module.
- `:presentation:albums:ui` owns immutable UI state/action/event-handler contracts and stateless `Content` composables; it must not depend on presenter.
- Keep the dependency graph acyclic: presenter -> UI, never UI -> presenter.
- The `:app` module owns all Navigation 3 entry providers, back-stack setup, and adaptive list-detail scene wiring.
- `:app` is the composition root and the only module that knows all concrete infrastructure implementations.
- Do not introduce dependency cycles.
- Add a module only when it has a clear boundary and independent reason to exist.

## Coding conventions

- Prefer immutable `data class` state and `val`.
- Use one public `StateFlow<UiState>` per screen ViewModel.
- Use `viewModelScope`; never use `GlobalScope`.
- Trigger one-time initial loads in ViewModel initialization, never from a recomposing screen `LaunchedEffect`.
- Model loading, content, empty, error, retry, and stale-cache states explicitly.
- Never swallow exceptions. Map failures to typed domain/application results or visible UI state.
- Use Koin annotations and generated modules. Do not use manual service locators, global dependency providers, unchecked ViewModel factories, or static global loggers.
- Use typed Navigation 3 destinations carrying `Album ID`; never pass whole DTOs or launch a separate detail Activity.
- Compose functions consume an external `modifier` once, at their root. Use independent internal modifiers for child layout.
- Use stable Lazy list keys and immutable item UI models.
- Do not attach custom image User-Agent headers.
- Ktor HTTP logging belongs in debug builds only.
- Do not retain Activity or View references in app-scoped objects.
- Analytics events are a sealed domain contract exposed through an `AnalyticsPort`; application use cases emit them.
- Keep both a no-op adapter and a DEBUG logging adapter. Select exactly one binding in `:app` using `BuildConfig.DEBUG`; release uses no-op.
- Keep Navigation 3 destination keys and all entry/adaptive scene wiring in `:app`; pass the detail key's `albumId` to Koin with `parametersOf`.
- Coil 3 uses its Ktor network fetcher so image requests share the Ktor HTTP stack.

## Persistence and paging rules

- Room is the single source of truth for all screen data.
- Network refresh writes Room transactionally.
- Favorites are locally owned state and must survive refresh and process restart for records still present in the remote catalog.
- A successful full-catalog response is authoritative: delete local album rows absent from that
  response, even if they were favorite. A failed/invalid refresh must not delete cached rows.
- Persist the All/Favorites list filter selection in Room; do not keep it only in composable or ViewModel memory.
- List paging is Room `PagingSource` -> `Pager` -> `Flow<PagingData<Album>>`.
- Do not add `RemoteMediator` unless the remote API becomes genuinely paginated.
- Detail observes the album from Room by Album ID and does not refetch the catalog.

## Testing rules

Tests are required with each production change.

Use:

- `runTest` for coroutine behavior.
- Turbine for Flow and StateFlow assertions.
- Fakes over mocks unless a fake is impractical.
- JVM tests use JUnit 5; Android instrumentation tests use JUnit 4.
- Room DAO/local data-source tests run as JVM tests with Room's `BundledSQLiteDriver` (no emulator).
- Paging helpers for `PagingData`.
- UI-library public composables have Compose previews; do not add UI-library instrumentation tests.
- User-visible behavior and Compose interaction tests live in the app instrumentation test suite.

Required test coverage includes:

- domain result and validation behavior;
- Ktor DTO mapping and network errors;
- Room persistence, favorite preservation for retained rows, and deletion of absent catalog rows;
- repository refresh reconciliation and stale-cache paths;
- use cases;
- list/detail ViewModel state transitions;
- favorite success, failure, and cross-screen consistency;
- configuration recreation;
- paging behavior;
- persisted All/Favorites filter restoration;
- analytics event emission and DEBUG/no-op adapter selection.

Useful commands:

```bash
./gradlew testDebugUnitTest
./gradlew connectedDebugAndroidTest
./gradlew assembleDebug assembleRelease
./gradlew :app:lintDebug :app:lintRelease
```

Do not leave template tests as evidence of coverage.

## Compose UI structure

- The feature presenter module owns stateful `AlbumListScreen` / `AlbumDetailScreen` composables. Each collects its ViewModel's `StateFlow<UiState>` and delegates rendering to the corresponding UI `Content` composable.
- The UI module is stateless: it owns `@Immutable` UI state/item models and stable event-handler/action contracts; presenters map domain/application data into these models.
- Keep UI composables to at most three parameters: `modifier`, one immutable `uiState`, and one stable `eventHandler`. For a simple, fixed action that is not expected to scale, a single clearly named lambda (for example, `onClick`) is acceptable.
- UI composables should externalize one public composable per file, other should be internal or preferably private.
- Organize `presentation:albums:ui` packages by `view`, `widget`, and `component`: views compose widgets; widgets compose components.
- Every public composable in the UI module must have at least one `@Preview`.
- UI-library previews are the preview strategy; Compose behavior/instrumentation tests belong in `:app` instrumentation tests.
- Keep the paging flow inside `AlbumListUiState`, as specified by the approved plan.

## Graphify usage

This project has a knowledge graph at `graphify-out`.

When `graphify-out/graph.json` exists:

1. Run Graphify before raw search or source reads for codebase questions:
   ```bash
   graphify query "<question>"
   ```
2. Use focused graph commands:
   ```bash
   graphify path "<A>" "<B>"
   graphify explain "<concept>"
   ```
3. Read raw source only after the graph identifies the relevant files or symbols.
4. For broad architecture review, read:
   ```text
   graphify-out/GRAPH_REPORT.md
   ```
5. After code changes:
   ```bash
   graphify update .
   ```
6. Graphify output changes are expected; do not dismiss them as churn.
7. During migration, use the SOURCE graph first:
   ```bash
   cd "/home/kaltoros/Desktop/Wevioo technical assesment/android-technical-test"
   graphify query "<question>"
   ```

## Migration workflow

- Follow `docs/MIGRATION_PLAN.md` one chunk at a time.
- Read the chunk inputs before editing.
- Do not modify out-of-scope files.
- Keep the build and required tests green before marking a chunk complete.
- Refresh Graphify after code changes.
- Commit one cohesive chunk at a time on the default branch.
- Use conventional, descriptive commit messages.
- Do not add co-author trailers unless explicitly requested.
- Stop and report blockers. Do not improvise a new architecture, library, module boundary, or workaround without approval.

## Definition of done

A chunk is complete only when:

1. Its requested code and tests are complete.
2. Its verification commands pass.
3. Graphify is refreshed when code changed.
4. Relevant documentation is updated.
5. The work is committed cleanly.

The migration is complete only when:

- unit tests are present and passing;
- debug and release builds work;
- the app does not systematically crash;
- rotation, dark mode, locale, resize, and adaptive list-detail behavior are verified;
- `docs/ARCHITECTURE.md`, `ROADMAP.md`, and `BUG_AND_TRAP_LEDGER.md` are current;
- the release gate in `docs/MIGRATION_PLAN.md` is satisfied.

## Do and do not

Do:

- preserve favorites for albums retained by a successful catalog refresh;
- delete albums missing from a successful authoritative full-catalog response, including their local favorite state;
- render stale cached data when remote refresh fails;
- show retryable errors distinctly from empty data;
- pass Album ID through typed Navigation 3 destinations;
- verify release shrinking on a real emulator/device;
- keep one launcher activity.

Do not:

- use `GlobalScope`;
- swallow errors;
- expose replay-less event streams as durable screen state;
- add another launcher Activity;
- use manual dependency containers;
- cast generic ViewModels unchecked;
- show "Track #";
- place Navigation 3 entry providers or adaptive scene wiring in presentation modules;
- make the UI module depend on the presenter module;
- place ViewModel collection in stateless UI `Content` composables;
- reuse caller modifiers on nested children;
- log HTTP traffic in release;
- persist fake analytics in SharedPreferences;
- attach custom image User-Agent headers;
- leave missing consumer ProGuard files;
- claim a bug is fixed without test or smoke evidence.

## Documentation and precedence

Key documents:

- `docs/MIGRATION_PLAN.md`: approved execution order and scope.
- `docs/ARCHITECTURE.md`: implemented architecture and choice justification.
- `BUG_AND_TRAP_LEDGER.md`: verified bug/trap status and evidence.
- `docs/ROADMAP.md`: future work, not delivered functionality.
- `README.md`: reviewer-facing setup and feature overview.
- `AGENTS.md`: mandatory agent workflow and development rules.

Conflict precedence:

1. Explicit owner instruction.
2. Approved `docs/MIGRATION_PLAN.md`.
3. `AGENTS.md`.
4. `docs/ARCHITECTURE.md`.
5. `BUG_AND_TRAP_LEDGER.md`.
6. `README.md`.
7. `docs/ROADMAP.md`.
