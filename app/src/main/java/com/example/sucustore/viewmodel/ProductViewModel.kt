package com.example.sucustore.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sucustore.SucuStoreApp
import com.example.sucustore.data.db.entity.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val productDao = SucuStoreApp.database.productDao()

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products = _products.asStateFlow()

    // 🔁 Cargar productos desde Room
    fun loadProducts() {
        viewModelScope.launch {
            _products.value = productDao.getAll()
        }
    }

    // ➕ Agregar un nuevo producto
    fun addProduct(product: Product) {
        viewModelScope.launch {
            productDao.insert(product)
            _products.value = productDao.getAll()
        }
    }

    // ❌ Eliminar un producto
    fun deleteProduct(product: Product) {
        viewModelScope.launch {
            productDao.delete(product)
            _products.value = productDao.getAll()
        }
    }
}