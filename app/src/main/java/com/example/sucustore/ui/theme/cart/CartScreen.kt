package com.example.sucustore.ui.theme.screens.cart

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sucustore.data.db.entity.CartItem
import com.example.sucustore.viewmodel.AuthViewModel
import com.example.sucustore.viewmodel.CartViewModel
import com.example.sucustore.viewmodel.OrderViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    onBack: () -> Unit = {},
    cartViewModel: CartViewModel = viewModel(),
    authViewModel: AuthViewModel = viewModel(),
    orderViewModel: OrderViewModel = viewModel()
) {
    val currentUser by authViewModel.currentUser.collectAsState()
    val cartItems by cartViewModel.cartItems.collectAsState()

    // 🔁 Cargar carrito del usuario logueado
    LaunchedEffect(currentUser) {
        currentUser?.let {
            cartViewModel.loadCart(it.id)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tu carrito 🛒") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                },
                actions = {
                    if (currentUser != null && cartItems.isNotEmpty()) {
                        TextButton(onClick = { cartViewModel.clearCart(currentUser!!.id) }) {
                            Text("Vaciar", color = MaterialTheme.colorScheme.onPrimary)
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top
        ) {
            if (currentUser == null) {
                Text("Debes iniciar sesión para ver tu carrito.")
                return@Column
            }

            if (cartItems.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Tu carrito está vacío 🌵")
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(cartItems) { item ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text("Producto ID: ${item.productId}")
                                    Text("Cantidad: ${item.quantity}")
                                }

                                IconButton(onClick = { cartViewModel.removeFromCart(item) }) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = "Eliminar",
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(Modifier.height(24.dp))

                val total = cartItems.sumOf { it.quantity * 1000.0 } // 💰 simula precio
                Text("Total: \$${"%.0f".format(total)}", style = MaterialTheme.typography.titleMedium)

                Spacer(Modifier.height(16.dp))

                Button(
                    onClick = {
                        // 🧾 Generar pedido y limpiar carrito
                        orderViewModel.createOrder(
                            userId = currentUser!!.id,
                            total = total,
                            details = "Pedido con ${cartItems.size} productos"
                        )
                        cartViewModel.clearCart(currentUser!!.id)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Finalizar compra 🌿")
                }
            }
        }
    }
}