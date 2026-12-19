/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.datasource

import androidx.paging.testing.asSnapshot
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.mapper.TrackRemoteMapper
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class TrackRemoteDataSourceImplTest {

    @Test
    fun `fetchCatalog requests expected endpoint and maps tracks`() = runTest {
        var requestedUrl: String? = null
        val mockEngine = MockEngine { request ->
            requestedUrl = request.url.toString()
            respond(
                content = """
                    [
                      {
                        "albumId": 1,
                        "id": 10,
                        "title": "Album Ten",
                        "url": "https://example.com/10.png",
                        "thumbnailUrl": "https://example.com/thumb/10.png",
                        "unknownField": "ignored"
                      }
                    ]
                """.trimIndent(),
                status = HttpStatusCode.OK,
                headers = headersOf(HttpHeaders.ContentType, "application/json")
            )
        }

        val dataSource = TrackRemoteDataSourceImpl(
            httpClient = createTestHttpClient(mockEngine),
            mapper = TrackRemoteMapper()
        )

        val albums = dataSource.observePagedTracks().asSnapshot()

        assertEquals(
            "https://leboncoin.github.io/android-technical-test/technical-test.json",
            requestedUrl
        )
        assertEquals(1, albums.size)
        assertEquals(10L, albums.first().id)
        assertEquals(1L, albums.first().albumId)
        assertEquals("Album Ten", albums.first().title)

    }

    @Test
    fun `fetchCatalog propagates HTTP error when response is not successful`() = runTest {
        val mockEngine = MockEngine {
            respond(
                content = "Internal Server Error",
                status = HttpStatusCode.InternalServerError
            )
        }

        val dataSource = TrackRemoteDataSourceImpl(
            httpClient = createTestHttpClient(mockEngine),
            mapper = TrackRemoteMapper()
        )

        assertFailsWith<ServerResponseException> {
            dataSource.fetchCatalog()
        }
    }

    @Test
    fun `fetchCatalog fails when DTO contains blank required field`() = runTest {
        val mockEngine = MockEngine {
            respond(
                content = """
                    [
                      {
                        "albumId": 1,
                        "id": 10,
                        "title": "",
                        "url": "https://example.com/10.png",
                        "thumbnailUrl": "https://example.com/thumb/10.png"
                      }
                    ]
                """.trimIndent(),
                status = HttpStatusCode.OK,
                headers = headersOf(HttpHeaders.ContentType, "application/json")
            )
        }

        val dataSource = TrackRemoteDataSourceImpl(
            httpClient = createTestHttpClient(mockEngine),
            mapper = TrackRemoteMapper()
        )

        assertFailsWith<IllegalArgumentException> {
            dataSource.fetchCatalog()
        }
    }

    private fun createTestHttpClient(mockEngine: MockEngine): HttpClient = HttpClient(mockEngine) {
        expectSuccess = true
        defaultRequest {
            url("https://leboncoin.github.io/")
        }
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
            })
        }
    }
}
