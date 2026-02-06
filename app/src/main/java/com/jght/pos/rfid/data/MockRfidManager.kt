package com.jght.pos.rfid.data

import com.jght.pos.rfid.domain.RfidManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

/**
 * A mock implementation of [RfidManager] for development and testing.
 * It simulates scanning RFID tags without needing actual hardware.
 */
class MockRfidManager : RfidManager {

    private val _scannedTags = MutableStateFlow<List<String>>(emptyList())
    override val scannedTags = _scannedTags.asStateFlow()

    private var scanJob: Job? = null
    private val coroutineScope = CoroutineScope(Dispatchers.Default)

    override fun startScan() {
        // Prevent multiple scan jobs from running
        if (scanJob?.isActive == true) return

        scanJob = coroutineScope.launch {
            while (true) {
                delay(1000) // Simulate delay between tag reads
                val newTag = "E28011700000020${UUID.randomUUID().toString().substring(0, 8).uppercase()}"
                _scannedTags.update { currentTags ->
                    if (currentTags.contains(newTag)) currentTags else currentTags + newTag
                }
            }
        }
    }

    override fun stopScan() {
        scanJob?.cancel()
        scanJob = null
    }

    override fun clear() {
        _scannedTags.value = emptyList()
    }

    override fun release() {
        stopScan()
    }
}
