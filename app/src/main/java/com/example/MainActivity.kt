package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.data.AppDatabase
import com.example.data.MisericordiasRepository
import com.example.ui.MisericordiasApp
import com.example.ui.MisericordiasViewModel
import com.example.ui.MisericordiasViewModelFactory
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    val database = AppDatabase.getDatabase(this)
    val repository = MisericordiasRepository(database)
    val factory = MisericordiasViewModelFactory(repository)
    val viewModel: MisericordiasViewModel by viewModels { factory }

    setContent {
      MyApplicationTheme {
        MisericordiasApp(viewModel = viewModel)
      }
    }
  }
}
