package com.ismael.tiendavirtualblue.ui.screens.products

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ismael.tiendavirtualblue.data.model.Product
import com.ismael.tiendavirtualblue.ui.navigation.AppScreens
import com.ismael.tiendavirtualblue.ui.screens.ProductCard
import com.ismael.tiendavirtualblue.ui.viewmodels.CartViewModel

@Composable
fun ProductsScreen(
    navController: NavController,
    viewModel: CartViewModel
) {

    val products = listOf(
        Product(
            id = 1,
            name = "Classic White T-Shirt",
            price = 18.50,
            imageUrl = "https://res.cloudinary.com/dk5jdv7d4/image/upload/v1724282390/tienda-virtual-blue/t-shirt-white_z9f8m5.jpg"
        ),
        Product(
            id = 2,
            name = "Slim-Fit Denim Jeans",
            price = 55.00,
            imageUrl = "https://res.cloudinary.com/dk5jdv7d4/image/upload/v1724282389/tienda-virtual-blue/jeans-slim_y7p4m2.jpg"
        ),
        Product(
            id = 3,
            name = "Black Leather Jacket",
            price = 120.00,
            imageUrl = "https://res.cloudinary.com/dk5jdv7d4/image/upload/v1724282389/tienda-virtual-blue/jacket-leather-black_u4h5jq.jpg"
        ),
        Product(
            id = 4,
            name = "Urban Running Sneakers",
            price = 89.90,
            imageUrl = "https://res.cloudinary.com/dk5jdv7d4/image/upload/v1724282389/tienda-virtual-blue/sneakers-urban_qg4kwo.jpg"
        )
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(products) { product ->

            ProductCard(
                product = product,

                // ✅ Añadir al carrito
                onAddToCartClicked = {
                    viewModel.addProduct(product)
                },

                // ✅ Ir al detalle (YA SIN ERROR)
                onClick = { id ->
                    navController.navigate(AppScreens.ProductoDetalle.crearRuta(id))
                }
            )
        }
    }
}
