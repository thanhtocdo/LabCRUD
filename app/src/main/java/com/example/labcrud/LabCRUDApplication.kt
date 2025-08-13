package com.example.labcrud

import android.app.Application
import com.example.labcrud.data.AppDatabase
import com.example.labcrud.data.CategoryRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class LabCRUDApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        // Initialize database and sample data
        val database = AppDatabase.getDatabase(this)
        val repository = CategoryRepository(database.categoryDao())
        
        // Initialize sample data in background
        CoroutineScope(Dispatchers.IO).launch {
            repository.initializeSampleData()
        }
    }
}
