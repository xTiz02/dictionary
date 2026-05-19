package com.prd.ghviewer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.prd.ghviewer.ui.DictViewerApp
import com.prd.ghviewer.ui.theme.GhviewerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GhviewerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DictViewerApp()
                }
            }
        }
    }
}


