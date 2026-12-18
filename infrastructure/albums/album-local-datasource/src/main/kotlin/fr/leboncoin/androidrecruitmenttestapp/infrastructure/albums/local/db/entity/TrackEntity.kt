package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "albums")
data class TrackEntity(
    @PrimaryKey val id: Long,
    val albumGroupingId: Long,
    val title: String,
    val imageUrl: String,
    val thumbnailUrl: String,
    val isFavorite: Boolean = false
)
