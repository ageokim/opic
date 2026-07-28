package com.kimminchul.opic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.kimminchul.opic.navigation.OpicApp
import com.kimminchul.opic.ui.theme.OpicTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OpicTheme {
                OpicApp()
            }
        }
    }
}
