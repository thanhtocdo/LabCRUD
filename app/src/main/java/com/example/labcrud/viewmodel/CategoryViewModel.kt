package com.example.labcrud.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.labcrud.data.CategoryRepository
import com.example.labcrud.model.Category
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CategoryViewModel(private val repository: CategoryRepository) : ViewModel() {
    
    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    
    private val _successMessage = MutableStateFlow<String?>(null)
    val successMessage: StateFlow<String?> = _successMessage.asStateFlow()
    
    init {
        loadCategories()
    }
    
    private fun loadCategories() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                repository.allCategories.collect { categories ->
                    _categories.value = categories
                }
            } catch (e: Exception) {
                _errorMessage.value = "Lỗi khi tải dữ liệu: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun addCategory(name: String, imageUrl: String, isActive: Boolean) {
        if (name.isBlank()) {
            _errorMessage.value = "Tên thể loại không được để trống"
            return
        }
        
        viewModelScope.launch {
            try {
                val category = Category(name = name.trim(), imageUrl = imageUrl.trim(), isActive = isActive)
                repository.insert(category)
                _successMessage.value = "Thêm thể loại thành công"
                clearMessages()
            } catch (e: Exception) {
                _errorMessage.value = "Lỗi khi thêm thể loại: ${e.message}"
            }
        }
    }
    
    fun updateCategory(category: Category) {
        if (category.name.isBlank()) {
            _errorMessage.value = "Tên thể loại không được để trống"
            return
        }
        
        viewModelScope.launch {
            try {
                repository.update(category)
                _successMessage.value = "Cập nhật thể loại thành công"
                clearMessages()
            } catch (e: Exception) {
                _errorMessage.value = "Lỗi khi cập nhật thể loại: ${e.message}"
            }
        }
    }
    
    fun deleteCategory(category: Category) {
        viewModelScope.launch {
            try {
                repository.delete(category)
                _successMessage.value = "Xóa thể loại thành công"
                clearMessages()
            } catch (e: Exception) {
                _errorMessage.value = "Lỗi khi xóa thể loại: ${e.message}"
            }
        }
    }
    
    fun clearMessages() {
        _errorMessage.value = null
        _successMessage.value = null
    }
    
    fun clearError() {
        _errorMessage.value = null
    }
    
    fun clearSuccess() {
        _successMessage.value = null
    }
}

class CategoryViewModelFactory(private val repository: CategoryRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CategoryViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CategoryViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
