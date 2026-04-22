package com.example.narekkk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.narekkk.di.AppModule
import com.example.narekkk.navigation.AppNavigation // Импорт из нового пакета
import com.example.narekkk.presentation.PhotosViewModel
import com.example.narekkk.ui.theme.NarekkkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NarekkkTheme {
                val viewModel: PhotosViewModel = viewModel(factory = AppModule.viewModelFactory)
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}