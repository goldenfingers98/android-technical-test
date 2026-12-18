package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.TrackEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TrackDao {

    @Query("SELECT * FROM tracks ORDER BY albumGroupingId ASC, id ASC")
    fun pagingSourceAll(): PagingSource<Int, TrackEntity>

    @Query("SELECT * FROM tracks WHERE isFavorite = 1 ORDER BY albumGroupingId ASC, id ASC")
    fun pagingSourceFavorites(): PagingSource<Int, TrackEntity>

    @Query("SELECT * FROM tracks WHERE id = :id")
    fun observeById(id: Long): Flow<TrackEntity?>

    @Query("SELECT id FROM tracks WHERE isFavorite = 1")
    suspend fun getFavoriteIds(): List<Long>

    @Upsert
    suspend fun upsertAll(entities: List<TrackEntity>)

    @Query("DELETE FROM tracks WHERE id NOT IN (:retainedIds)")
    suspend fun deleteAbsent(retainedIds: List<Long>)

    @Query("DELETE FROM tracks")
    suspend fun deleteAll()

    @Query("UPDATE tracks SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun setFavorite(id: Long, isFavorite: Boolean)

    @Transaction
    suspend fun replaceCatalogPreservingFavorites(items: List<TrackEntity>) {
        if (items.isEmpty()) {
            deleteAll()
            return
        }
        val favoriteIds = getFavoriteIds().toSet()
        val merged = items.map { entity ->
            entity.copy(isFavorite = entity.id in favoriteIds)
        }
        deleteAll()
        upsertAll(merged)
    }
}
