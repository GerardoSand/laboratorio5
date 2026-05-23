package com.pdm0126.laboratorio5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.pdm0126.laboratorio5.ui.theme.Laboratorio5Theme
import com.pdm0126.laboratorio5.viewModel.GeneralViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: GeneralViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Laboratorio5Theme {
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}
