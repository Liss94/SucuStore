package com.example.sucustore.ui.theme.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sucustore.viewmodel.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onLogout: () -> Unit = {},
    onProductsClick: () -> Unit = {},
    onOrdersClick: () -> Unit = {},
    onCartClick: () -> Unit = {},
    authViewModel: AuthViewModel
) {
    val currentUser = authViewModel.currentUser.value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Bienvenido a SucuStore 🌿") },
                actions = {
                    TextButton(onClick = onLogout) {
                        Text("Cerrar sesión", color = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Hola, ${currentUser?.name ?: "usuario"} 👋",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(32.dp))

            Button(
                onClick = onProductsClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ver productos 🌱")
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = onCartClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ir al carrito 🛒")
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = onOrdersClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Historial de pedidos 🧾")
            }
        }
    }
}
