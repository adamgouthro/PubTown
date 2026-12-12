


package com.example.pubtown.data

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.example.pubtown.data.dao.pubdao
import com.example.pubtown.data.dao.favouritedao
import com.example.pubtown.data.dao.visiteddao
import com.example.pubtown.data.dao.markersdao
import com.example.pubtown.data.entity.pub
import com.example.pubtown.data.entity.Markers

@Database(
    entities = [pub::class, Markers::class],
    version = 3,
    exportSchema = false
)
abstract class pubtowndatabase : RoomDatabase() {

    abstract fun pubdao(): pubdao

    abstract fun favouritedao(): favouritedao

    abstract fun visiteddao(): visiteddao

    abstract fun markersdao(): markersdao

    companion object {

        @Volatile
        private var INSTANCE: pubtowndatabase? = null

        @Synchronized
        fun getDatabase(context: Context): pubtowndatabase {

            return INSTANCE ?: Room.databaseBuilder<pubtowndatabase>(
                context.applicationContext,
                "pubtowndatabase.db"
            )
                .createFromAsset("pubtowndatabase.db")
                .setDriver(BundledSQLiteDriver())
                .build()
                .also { INSTANCE = it }
        }
    }
}

