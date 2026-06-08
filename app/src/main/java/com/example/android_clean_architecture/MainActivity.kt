package com.example.android_clean_architecture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.android_clean_architecture.presentation.movie_list.MovieListScreen
import com.example.android_clean_architecture.ui.theme.AndroidcleanarchitectureTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidcleanarchitectureTheme {
                MovieListScreen(viewModel = hiltViewModel())
            }
        }
    }
}
