
package com.example.pubtown.data.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "markers")
data class Markers(
    @PrimaryKey
    val id: Int = 0,

    val marker: String = "beer"
)
