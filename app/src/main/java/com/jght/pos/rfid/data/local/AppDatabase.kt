package com.jght.pos.rfid.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

/**
 * The main database class for the application.
 */
@Database(entities = [Asset::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun assetDao(): AssetDao
}
