package com.ismael.tiendavirtualblue.ui.screens.products

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ismael.tiendavirtualblue.R
import com.ismael.tiendavirtualblue.data.model.Product
import com.ismael.tiendavirtualblue.ui.viewmodels.CartViewModel

@Composable
fun ProductDetailScreen(
    productId: Int,
    viewModel: CartViewModel
) {

    val productos = listOf(
        Triple(R.drawable.camiseta1, "Camiseta Oversize Negra", 59900),
        Triple(R.drawable.camiseta2, "Camiseta Anime Blanca", 49900),
        Triple(R.drawable.camiseta3, "Camiseta Deportiva Azul", 45900),
        Triple(R.drawable.camiseta4, "Camiseta Streetwear Roja", 55900)
    )

    val safeIndex = productId.coerceIn(0, productos.size - 1)
    val (imagen, nombre, precio) = productos[safeIndex]

    var tallaSeleccionada by remember { mutableStateOf<String?>(null) }
    val tallas = listOf("S", "M", "L", "XL")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A))
            .padding(16.dp)
    ) {

        Image(
            painter = painterResource(id = imagen),
            contentDescription = nombre,
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
                .clip(RoundedCornerShape(20.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = nombre,
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "$$precio COP",
            color = Color(0xFF0EA5A0),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 10.dp)
        )

        Text(
            text = "Tallas disponibles",
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium
        )

        Row(
            modifier = Modifier.padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            tallas.forEach { talla ->
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (tallaSeleccionada == talla)
                                Color(0xFF0EA5A0)
                            else
                                Color(0xFF1E293B)
                        )
                        .clickable { tallaSeleccionada = talla }
                        .padding(vertical = 10.dp, horizontal = 18.dp)
                ) {
                    Text(
                        text = talla,
                        color = Color.White,
                        fontSize = 16.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // ✅ BOTÓN CORRECTO — AHORA USA addProduct
        Button(
            onClick = {

                val product = Product(
                    id = productId,
                    name = nombre,
                    price = precio.toDouble(),
                    imageUrl = ""
                )

                viewModel.addProduct(product)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0EA5A0))
        ) {
            Text(
                text = "Añadir al carrito",
                fontSize = 18.sp,
                color = Color.White
            )
        }
    }
}
