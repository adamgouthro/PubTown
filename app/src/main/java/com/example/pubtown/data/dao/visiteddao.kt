package com.example.pubtown.data.dao




import androidx.room3.Dao
import androidx.room3.Query
import com.example.pubtown.data.entity.pub
import kotlinx.coroutines.flow.Flow

@Dao
interface visiteddao {

    // Get all visited pubs
    @Query("SELECT * FROM pubs WHERE isvisited = 1 ORDER BY name ASC")
    fun getVisited(): Flow<List<pub>>

    // Add a pub to visited
    @Query("UPDATE pubs SET isvisited = 1 WHERE id = :pubId")
    suspend fun addVisited(pubId: Int)

    // Remove a pub from visited
    @Query("UPDATE pubs SET isvisited = 0 WHERE id = :pubId")
    suspend fun removeVisited(pubId: Int)

    // Check if a pub is visited
    @Query("SELECT isvisited FROM pubs WHERE id = :pubId")
    fun isVisited(pubId: Int): Flow<Boolean>
}