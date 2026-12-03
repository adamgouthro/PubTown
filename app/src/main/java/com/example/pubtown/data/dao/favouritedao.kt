
package com.example.pubtown.data.dao

import androidx.room3.Dao
import androidx.room3.Query
import com.example.pubtown.data.entity.pub
import kotlinx.coroutines.flow.Flow

@Dao
interface favouritedao {

    // Get all favourited pubs
    @Query("SELECT * FROM pubs WHERE isfavourite = 1 ORDER BY name ASC")
    fun getFavourites(): Flow<List<pub>>

    // Add a pub to favourites
    @Query("UPDATE pubs SET isfavourite = 1 WHERE id = :pubId")
    suspend fun addFavourite(pubId: Int)

    // Remove a pub from favourites
    @Query("UPDATE pubs SET isfavourite = 0 WHERE id = :pubId")
    suspend fun removeFavourite(pubId: Int)

    // Check if a pub is favourited
    @Query("SELECT isfavourite FROM pubs WHERE id = :pubId")
    fun isFavourite(pubId: Int): Flow<Boolean>
}

