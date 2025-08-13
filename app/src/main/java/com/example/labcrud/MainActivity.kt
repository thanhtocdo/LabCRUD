package com.example.labcrud

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.labcrud.data.AppDatabase
import com.example.labcrud.data.CategoryRepository
import com.example.labcrud.navigation.AppNavigation
import com.example.labcrud.ui.theme.LabCRUDTheme
import com.example.labcrud.viewmodel.CategoryViewModel
import com.example.labcrud.viewmodel.CategoryViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LabCRUDTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val database = AppDatabase.getDatabase(this)
                    val repository = CategoryRepository(database.categoryDao())
                    val viewModel: CategoryViewModel = viewModel(
                        factory = CategoryViewModelFactory(repository)
                    )
                    
                    AppNavigation(viewModel = viewModel)
                }
            }
        }
    }
}