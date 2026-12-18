/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.TrackEntity
import kotlinx.coroutines.flow.Flow

/**
 * Provides Room queries and transactional catalog updates for album items.
 */
@Dao
interface TrackDao {

    /**
     * Creates a paging source for all items ordered by Album ID and Track ID.
     */
    @Query("SELECT * FROM tracks ORDER BY albumId ASC, id ASC")
    fun pagingSourceAll(): PagingSource<Int, TrackEntity>

    /**
     * Creates a paging source for favorites ordered by Album ID and Track ID.
     */
    @Query("SELECT * FROM tracks WHERE isFavorite = 1 ORDER BY albumId ASC, id ASC")
    fun pagingSourceFavorites(): PagingSource<Int, TrackEntity>

    /**
     * Observes the local row for a given Track ID, or null when it is absent.
     * @param id Album ID to observe.
     */
    @Query("SELECT * FROM tracks WHERE id = :id")
    fun observeById(id: Long): Flow<TrackEntity?>

    /**
     * Returns the Album IDs currently marked as favorites.
     */
    @Query("SELECT id FROM tracks WHERE isFavorite = 1")
    suspend fun getFavoriteIds(): List<Long>

    /**
     * Inserts or replaces the supplied catalog rows.
     * @param entities Rows to persist.
     */
    @Upsert
    suspend fun upsertAll(entities: List<TrackEntity>)

    /**
     * Deletes catalog rows whose Track IDs are not retained by the new catalog.
     * @param retainedIds Track IDs present in the authoritative response.
     */
    @Query("DELETE FROM tracks WHERE id NOT IN (:retainedIds)")
    suspend fun deleteAbsent(retainedIds: List<Long>)

    /**
     * Deletes every catalog row.
     */
    @Query("DELETE FROM tracks")
    suspend fun deleteAll()

    /**
     * Updates the favorite flag for a local row.
     * @param id Track ID of the row to update.
     * @param isFavorite Whether the row should be favorite.
     */
    @Query("UPDATE tracks SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun setFavorite(id: Long, isFavorite: Boolean)

    /**
     * Atomically replaces the catalog while retaining favorite flags for IDs in the response.
     * @param items Rows from the successful authoritative catalog response.
     */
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
