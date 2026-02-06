package com.jght.pos.rfid

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel

@Composable
fun RfidScreen(
    modifier: Modifier = Modifier,
    viewModel: RfidViewModel = koinViewModel()
) {
    val scannedTags by viewModel.scannedTags.collectAsState()
    var showBarcodeScanner by remember { mutableStateOf(false) }
    var lastScannedBarcode by remember { mutableStateOf<String?>(null) }

    if (showBarcodeScanner) {
        BarcodeScannerScreen(onBarcodeScanned = {
            lastScannedBarcode = it
            showBarcodeScanner = false
        })
    } else {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(onClick = { viewModel.startScan() }) {
                    Text("Iniciar Escaneo")
                }
                Button(onClick = { viewModel.stopScan() }) {
                    Text("Detener Escaneo")
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { showBarcodeScanner = true })
            {
                Text("Escanear Código de Barras")
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (lastScannedBarcode != null) {
                Text(
                    text = "Último código escaneado:",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = lastScannedBarcode!!,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))
            }


            Text(
                text = "Tags Encontrados: ${scannedTags.size}",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(scannedTags) { tag ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Text(
                            text = tag,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}
