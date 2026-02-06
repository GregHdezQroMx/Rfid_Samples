package com.jght.pos.rfid.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for the Asset entity.
 */
@Dao
interface AssetDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(asset: Asset)

    @Query("SELECT * FROM assets WHERE barcode = :barcode LIMIT 1")
    suspend fun getAssetByBarcode(barcode: String): Asset?

    @Query("SELECT * FROM assets ORDER BY id DESC")
    fun getAllAssets(): Flow<List<Asset>>

    @Query("DELETE FROM assets")
    suspend fun deleteAll()
}
