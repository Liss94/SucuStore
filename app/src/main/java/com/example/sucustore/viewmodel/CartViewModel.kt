package com.example.sucustore.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sucustore.SucuStoreApp
import com.example.sucustore.data.db.entity.CartItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CartViewModel : ViewModel() {

    private val cartDao = SucuStoreApp.database.cartDao()

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems = _cartItems.asStateFlow()

    // 🧾 Cargar carrito del usuario
    fun loadCart(userId: Int) {
        viewModelScope.launch {
            _cartItems.value = cartDao.getCartByUser(userId)
        }
    }

    // ➕ Agregar producto (si ya existe, aumenta cantidad)
    fun addToCart(userId: Int, productId: Int, quantity: Int) {
        viewModelScope.launch {
            val existing = cartDao.getCartByUser(userId).find { it.productId == productId }
            if (existing == null) {
                cartDao.insert(CartItem(userId = userId, productId = productId, quantity = quantity))
            } else {
                // Si ya existe, actualizar cantidad
                cartDao.clearCart(userId)
                val updatedList = _cartItems.value.toMutableList()
                updatedList.add(CartItem(userId = userId, productId = productId, quantity = existing.quantity + quantity))
                _cartItems.value = updatedList
            }
            _cartItems.value = cartDao.getCartByUser(userId)
        }
    }

    // ❌ Eliminar producto individual
    fun removeFromCart(cartItem: CartItem) {
        viewModelScope.launch {
            cartDao.delete(cartItem)
            _cartItems.value = cartDao.getCartByUser(cartItem.userId)
        }
    }

    // 🧹 Vaciar carrito
    fun clearCart(userId: Int) {
        viewModelScope.launch {
            cartDao.clearCart(userId)
            _cartItems.value = emptyList()
        }
    }
}