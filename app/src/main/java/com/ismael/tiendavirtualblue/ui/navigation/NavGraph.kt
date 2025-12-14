package com.ismael.tiendavirtualblue.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.ismael.tiendavirtualblue.ui.screens.cart.CartScreen
import com.ismael.tiendavirtualblue.ui.screens.ColeccionScreen
import com.ismael.tiendavirtualblue.ui.screens.HomeScreen
import com.ismael.tiendavirtualblue.ui.screens.ProfileScreen
import com.ismael.tiendavirtualblue.ui.screens.products.ProductDetailScreen
import com.ismael.tiendavirtualblue.ui.screens.products.ProductsScreen
import com.ismael.tiendavirtualblue.ui.viewmodels.CartViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    val cartViewModel: CartViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = AppScreens.Home.route,
        modifier = modifier
    ) {

        // ✅ HOME
        composable(AppScreens.Home.route) {
            HomeScreen(navController = navController)
        }

        // ✅ PRODUCTOS
        composable(AppScreens.Productos.route) {
            ProductsScreen(
                navController = navController,
                viewModel = cartViewModel
            )
        }

        // ✅ CARRITO
        composable(AppScreens.Carrito.route) {
            CartScreen(viewModel = cartViewModel)
        }

        // ✅ PERFIL
        composable(AppScreens.Perfil.route) {
            ProfileScreen()
        }

        // ✅ COLECCIÓN POR NOMBRE
        composable(
            route = AppScreens.Coleccion.route,
            arguments = listOf(navArgument("nombre") { type = NavType.StringType })
        ) { backStackEntry ->

            val nombre = backStackEntry.arguments?.getString("nombre") ?: "Colección"

            ColeccionScreen(nombreColeccion = nombre)
        }

        // ✅ DETALLE DEL PRODUCTO
        composable(
            route = AppScreens.ProductoDetalle.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getInt("id") ?: 0

            ProductDetailScreen(
                productId = id,
                viewModel = cartViewModel
            )
        }
    }
}
