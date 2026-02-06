package com.jght.pos.rfid

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jght.pos.rfid.domain.RfidManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class RfidViewModel(
    private val rfidManager: RfidManager
) : ViewModel() {

    val scannedTags: StateFlow<List<String>> = rfidManager.scannedTags.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun startScan() {
        rfidManager.clear()
        rfidManager.startScan()
    }

    fun stopScan() {
        rfidManager.stopScan()
    }

    override fun onCleared() {
        super.onCleared()
        rfidManager.release()
    }
}
