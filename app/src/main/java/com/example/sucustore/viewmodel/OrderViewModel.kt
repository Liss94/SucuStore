package com.example.sucustore.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sucustore.SucuStoreApp
import com.example.sucustore.data.db.entity.Order
import com.example.sucustore.data.repo.OrderRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class OrderViewModel : ViewModel() {

    private val orderDao = SucuStoreApp.database.orderDao()
    private val repo = OrderRepository(orderDao)

    private val _orders = MutableStateFlow<List<Order>>(emptyList())
    val orders = _orders.asStateFlow()

    fun loadOrders(userId: Int) {
        viewModelScope.launch {
            _orders.value = repo.getOrders(userId)
        }
    }

    fun createOrder(userId: Int, total: Double, details: String) {
        viewModelScope.launch {
            val order = Order(userId = userId, total = total, details = details)
            repo.addOrder(order)
            _orders.value = repo.getOrders(userId)
        }
    }
}