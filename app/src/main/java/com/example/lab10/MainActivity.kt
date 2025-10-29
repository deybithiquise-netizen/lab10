package com.example.lab10

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
// Imports innecesarios eliminados para mayor claridad
import com.example.lab10.ui.theme.Lab10Theme
import com.example.lab10.view.SeriesApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab10Theme {
                // Llama a tu composable principal directamente.
                // Él ya contiene su propio Scaffold que maneja el layout.
                SeriesApp()
            }
        }
    }
}
