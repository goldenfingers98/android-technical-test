package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.datasource

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.remote.AlbumRemoteDataSource
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.mapper.AlbumRemoteMapper
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.model.AlbumResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.koin.core.annotation.Single

@Single
class AlbumRemoteDataSourceImpl(
    private val httpClient: HttpClient,
    private val mapper: AlbumRemoteMapper
) : AlbumRemoteDataSource {

    override suspend fun fetchCatalog(): List<Album> {
        val albums: List<AlbumResponseDto> = httpClient
            .get("android-technical-test/technical-test.json")
            .body()
        return mapper.mapList(albums)
    }

    override fun fetchAlbums(): Flow<PagingData<Album>> = flow {
        emit(PagingData.from(fetchCatalog()))
    }
}
