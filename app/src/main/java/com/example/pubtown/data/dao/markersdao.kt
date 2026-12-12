
package com.example.pubtown.data.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import com.example.pubtown.data.entity.Markers
import kotlinx.coroutines.flow.Flow

@Dao
interface markersdao {

    // Get the selected marker
    @Query("SELECT * FROM markers WHERE id = 0")
    fun getMarkers(): Flow<Markers?>

    // Save the selected marker
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveMarker(markers: Markers)
}
