# Leboncoin Albums App

A native Android application for browsing the Leboncoin album-item catalog from
the [technical-test API](https://leboncoin.github.io/android-technical-test/technical-test.json).
The app is built with Kotlin and Jetpack Compose and uses an offline-first design:
Room is the source of truth for catalog screens, and favorites and the list filter
persist locally.

## Features

- Browse a paged catalog and filter it to favorites.
- Open item details and toggle favorites.
- Keep cached catalog data available when refreshes fail.
- Adapt the list and detail experience to compact and expanded layouts.

The app distinguishes **Album ID** (`id`) from **Album Grouping ID** (`albumId`).

## Architecture and technology

The project uses feature-oriented modules and Hexagonal Architecture. Domain and
application code define contracts and use cases; infrastructure provides Ktor
networking and Room persistence; presentation separates stateful presenters from
stateless Compose UI; and `:app` wires dependencies and Navigation 3.

Main technologies include Kotlin, Jetpack Compose, Material 3, Koin, Ktor, Room,
Paging, Navigation 3, and Coil 3 with its Ktor network fetcher.

## Build and test

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
./gradlew connectedDebugAndroidTest
```

## Project documentation

- [Architecture and technical decisions](docs/ARCHITECTURE.md)
- [Migration plan and verification gates](docs/MIGRATION_PLAN.md)
- [Bug diagnosis and evidence](docs/BUG_DIAGNOSIS_REPORT.md)
- [Future work](docs/ROADMAP.md)
