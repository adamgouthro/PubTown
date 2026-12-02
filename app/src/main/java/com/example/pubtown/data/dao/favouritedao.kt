package com.example.pubtown.data.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import com.example.pubtown.data.entity.pub

@Dao
interface favouritedao {
    @Query("SELECT * FROM user")
    suspend fun getAll(): List<pub>

    @Query("SELECT * FROM user WHERE uid IN (:userIds)")
    suspend fun loadAllByIds(userIds: IntArray): List<pub>

    @Query(
        """
        SELECT * FROM user
        WHERE first_name LIKE :first AND last_name LIKE :last LIMIT 1
        """
    )
    suspend fun findByName(first: String, last: String): pub

    @Insert
    suspend fun insertAll(vararg users: pub)

    @Delete
    suspend fun delete(user: pub)
}