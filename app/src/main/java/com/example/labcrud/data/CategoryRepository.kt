package com.example.labcrud.data

import com.example.labcrud.model.Category
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class CategoryRepository(private val categoryDao: CategoryDao) {
    
    val allCategories: Flow<List<Category>> = categoryDao.getAllCategories()
    
    suspend fun insert(category: Category): Long {
        return categoryDao.insertCategory(category)
    }
    
    suspend fun update(category: Category) {
        categoryDao.updateCategory(category)
    }
    
    suspend fun delete(category: Category) {
        categoryDao.deleteCategory(category)
    }
    
    suspend fun deleteById(id: Int) {
        categoryDao.deleteCategoryById(id)
    }
    
    suspend fun getById(id: Int): Category? {
        return categoryDao.getCategoryById(id)
    }
    
    // Initialize with sample data
    suspend fun initializeSampleData() {
        val sampleCategories = listOf(
            Category(name = "Điện thoại", imageUrl = "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=400", isActive = true),
            Category(name = "Laptop", imageUrl = "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=400", isActive = true),
            Category(name = "Máy tính bảng", imageUrl = "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=400", isActive = true),
            Category(name = "Đồng hồ thông minh", imageUrl = "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=400", isActive = true),
            Category(name = "Tai nghe", imageUrl = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400", isActive = false),
            Category(name = "Loa", imageUrl = "https://images.unsplash.com/photo-1545454675-3531b543be5d?w=400", isActive = true),
            Category(name = "Camera", imageUrl = "https://images.unsplash.com/photo-1516035069371-29a1b244cc32?w=400", isActive = true),
            Category(name = "Gaming", imageUrl = "https://images.unsplash.com/photo-1542751371-adc38448a05e?w=400", isActive = false)
        )
        
        sampleCategories.forEach { category ->
            categoryDao.insertCategory(category)
        }
    }
}
