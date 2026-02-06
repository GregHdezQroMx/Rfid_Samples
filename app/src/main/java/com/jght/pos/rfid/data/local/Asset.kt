package com.jght.pos.rfid.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Represents an asset entity in the local database.
 */
@Entity(tableName = "assets")
data class Asset(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val barcode: String,
    val description: String,
    val rfidTag: String? = null,
    val status: String
)
