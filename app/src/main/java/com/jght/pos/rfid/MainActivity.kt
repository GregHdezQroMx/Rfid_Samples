package com.jght.pos.rfid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.jght.pos.rfid.ui.theme.RFIDTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RFIDTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RfidScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
