
package com.example.pubtown.data.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "pubs")
data class pub(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "name")
    val name: String,

    @ColumnInfo(name = "description")
    val description: String,

    @ColumnInfo(name = "latitude")
    val latitude: Double,

    @ColumnInfo(name = "longitude")
    val longitude: Double,

    @ColumnInfo(name = "address")
    val address: String,

    @ColumnInfo(name = "hours")
    val hours: String,

    @ColumnInfo(name = "isfavourite")
    val isfavourite: Boolean = false,


    @ColumnInfo(name = "isvisited")
    val isvisited: Boolean = false



)

