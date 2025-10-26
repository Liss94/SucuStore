package com.example.sucustore.data.repo

import com.example.sucustore.SucuStoreApp
import com.example.sucustore.data.db.entity.Product

class ProductRepository {

    private val productDao = SucuStoreApp.database.productDao()

    suspend fun insertProduct(product: Product): Long {
        return productDao.insert(product)
    }

    suspend fun getAllProducts(): List<Product> {
        return productDao.getAll()
    }

    suspend fun updateProduct(product: Product) {
        productDao.update(product)
    }

    suspend fun deleteProduct(product: Product) {
        productDao.delete(product)
    }
}