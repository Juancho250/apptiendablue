package com.ismael.tiendavirtualblue.ui.screens.cart

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ismael.tiendavirtualblue.ui.viewmodels.CartViewModel



@Composable
fun CartScreen(
    viewModel: CartViewModel
) {
    val cartItems by viewModel.cartItems.collectAsState()
    val total by viewModel.totalPrice.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Carrito de compras",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (cartItems.isEmpty()) {
            Text("Tu carrito está vacío")
        } else {

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(cartItems) { item ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Column {
                            Text(item.product.name)
                            Text("Precio: $${item.product.price}")
                            Text("Cantidad: ${item.quantity}")
                        }

                        Row {

                            Button(onClick = { viewModel.decreaseProduct(item.product) }) {
                                Text("-")
                            }

                            Spacer(modifier = Modifier.width(6.dp))

                            Button(onClick = { viewModel.addProduct(item.product) }) {
                                Text("+")
                            }

                            Spacer(modifier = Modifier.width(6.dp))

                            Button(onClick = { viewModel.removeProduct(item.product) }) {
                                Text("X")
                            }
                        }
                    }

                    Divider()
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Total: $${"%.2f".format(total)}",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { viewModel.clearCart() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Vaciar carrito")
            }
        }
    }
}

