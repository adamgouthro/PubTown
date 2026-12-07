
package com.example.pubtown.data.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import com.example.pubtown.data.entity.pub
import kotlinx.coroutines.flow.Flow

@Dao
interface pubdao {

    // Get all pubs
    @Query("SELECT * FROM pubs ORDER BY name ASC")
    fun getAllPubs(): Flow<List<pub>>

    // Get a pub by ID
    @Query("SELECT * FROM pubs WHERE id = :pubId")
    suspend fun getPubById(pubId: Int): pub?

    // Search pubs by name
    @Query("SELECT * FROM pubs WHERE name LIKE '%' || :searchQuery || '%'")
    fun searchPubs(searchQuery: String): Flow<List<pub>>

    // Insert a pub
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPub(pub: pub)

    // Delete a pub
    @Delete
    suspend fun deletePub(pub: pub)
}
