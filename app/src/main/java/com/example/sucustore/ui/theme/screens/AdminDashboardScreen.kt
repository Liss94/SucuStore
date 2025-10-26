package com.example.sucustore.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sucustore.data.db.entity.Order
import com.example.sucustore.data.db.entity.Product
import kotlinx.coroutines.flow.Flow

@Composable
fun AdminDashboardScreen(
    productsFlow: Flow<List<Product>>,
    ordersFlow: Flow<List<Order>>,
    onNewProduct: () -> Unit,
    onEdit: (Product) -> Unit,
    onDelete: (Product) -> Unit
) {
    val products by productsFlow.collectAsState(initial = emptyList())
    val orders by ordersFlow.collectAsState(initial = emptyList())

    Column(Modifier.padding(12.dp)) {
        Text("Admin", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))
        Button(onClick = onNewProduct) { Text("Nuevo producto") }
        Spacer(Modifier.height(8.dp))
        Text("Productos (${products.size})")
        products.forEach {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("${it.name} - $${it.price} (stock ${it.stock})")
                Row {
                    TextButton(onClick = { onEdit(it) }) { Text("Editar") }
                    TextButton(onClick = { onDelete(it) }) { Text("Eliminar") }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text("Pedidos (${orders.size})")
        orders.forEach { o -> Text("Orden #${o.id} — $${o.total} — ${o.status}") }
    }
}