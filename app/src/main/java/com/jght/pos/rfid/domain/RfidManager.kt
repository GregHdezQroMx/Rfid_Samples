package com.jght.pos.rfid.domain

import kotlinx.coroutines.flow.StateFlow

/**
 * Interface to abstract the RFID reading functionality.
 */
interface RfidManager {
    /**
     * A flow that emits the list of scanned RFID tags.
     */
    val scannedTags: StateFlow<List<String>>

    /**
     * Starts the RFID scan.
     */
    fun startScan()

    /**
     * Stops the RFID scan.
     */
    fun stopScan()

    /**
     * Clears the list of scanned tags.
     */
    fun clear()

    /**
     * Releases any resources held by the manager.
     */
    fun release()
}
