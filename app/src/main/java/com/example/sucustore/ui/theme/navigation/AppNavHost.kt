ackage com.example.sucustore.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.sucustore.ui.theme.screens.auth.LoginScreen
import com.example.sucustore.ui.theme.screens.auth.RegisterScreen
import com.example.sucustore.ui.theme.screens.home.HomeScreen
import com.example.sucustore.ui.theme.screens.product.ProductScreen
import com.example.sucustore.ui.theme.screens.product.ProductDetailScreen
import com.example.sucustore.ui.theme.screens.cart.CartScreen
import com.example.sucustore.ui.theme.screens.order.OrderScreen
import com.example.sucustore.viewmodel.AuthViewModel
import kotlinx.coroutines.runBlocking
import com.example.sucustore.SucuStoreApp

@Composable
fun AppNavHost(
    navController: NavHostController,
    authViewModel: AuthViewModel
) {
    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        // 🟢 Login
        composable("login") {
            LoginScreen(
                onRegisterClick = { navController.navigate("register") },
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                authViewModel = authViewModel
            )
        }

        // 🟡 Registro
        composable("register") {
            RegisterScreen(
                onLoginClick = { navController.popBackStack("login", inclusive = false) },
                onRegisterSuccess = {
                    navController.navigate("login") {
                        popUpTo("register") { inclusive = true }
                    }
                },
                authViewModel = authViewModel
            )
        }

        // 🏡 Pantalla principal (Home)
        composable("home") {
            HomeScreen(
                onLogout = {
                    authViewModel.logout()
                    navController.navigate("login") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                onProductsClick = { navController.navigate("products") },
                authViewModel = authViewModel,
                onOrdersClick = { navController.navigate("orders") },
                onCartClick = { navController.navigate("cart") }
            )
        }

        // 🌿 Lista de productos
        composable("products") {
            ProductScreen(
                onProductClick = { product ->
                    navController.navigate("productDetail/${product.id}")
                }
            )
        }

        // 🪷 Detalle de producto
        composable("productDetail/{productId}") { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId")?.toIntOrNull()
            val product = runBlocking {
                productId?.let { id ->
                    val allProducts =
                        SucuStoreApp.database.productDao().getAll()
                    allProducts.find { it.id == id }
                }
            }

            if (product != null) {
                ProductDetailScreen(
                    product = product,
                    onBack = { navController.popBackStack() },
                    onGoToCart = { navController.navigate("cart") }
                )
            }
        }

        // 🛒 Carrito
        composable("cart") {
            CartScreen(
                onBack = { navController.popBackStack() },
                authViewModel = authViewModel
            )
        }

        // 🧾 Historial de pedidos
        composable("orders") {
            OrderScreen(
                onBack = { navController.popBackStack() },
                authViewModel = authViewModel
            )
        }
    }
}