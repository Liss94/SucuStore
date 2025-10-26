package com.example.sucustore.ui.theme.screens.product

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sucustore.data.db.entity.Product
import com.example.sucustore.viewmodel.AuthViewModel
import com.example.sucustore.viewmodel.CartViewModel
import com.example.sucustore.viewmodel.OrderViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    product: Product,
    onBack: () -> Unit = {},
    onGoToCart: () -> Unit = {},
    cartViewModel: CartViewModel = viewModel(),
    authViewModel: AuthViewModel = viewModel(),
    orderViewModel: OrderViewModel = viewModel()
) {
    val currentUser by authViewModel.currentUser.collectAsState()
    var addedToCart by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(product.name) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(product.name, style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(8.dp))
                Text("💰 Precio: \$${product.price}")
                Spacer(Modifier.height(8.dp))
                Text("📦 Descripción: ${product.description}")
            }

            Column {
                if (currentUser == null) {
                    Text("Debes iniciar sesión para comprar productos.", color = MaterialTheme.colorScheme.error)
                } else {
                    if (!addedToCart) {
                        Button(
                            onClick = {
                                cartViewModel.addToCart(currentUser!!.id, product.id, 1)
                                addedToCart = true
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Agregar al carrito 🛒")
                        }
                    } else {
                        Button(
                            onClick = onGoToCart,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Ver carrito 🛍️")
                        }
                    }

                    Spacer(Modifier.height(12.dp))

                    Button(
                        onClick = {
                            // Crear pedido inmediato (opcional)
                            orderViewModel.createOrder(
                                userId = currentUser!!.id,
                                total = product.price,
                                details = "1 x ${product.name}"
                            )
                            onGoToCart()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Comprar ahora 🌿")
                    }
                }
            }
        }
    }
}