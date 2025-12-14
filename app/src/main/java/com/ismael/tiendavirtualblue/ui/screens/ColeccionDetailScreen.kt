package com.ismael.tiendavirtualblue.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ismael.tiendavirtualblue.R

@Composable
fun ColeccionDetailScreen(nombre: String) {

    // Ejemplo temporal de productos. Luego lo conectamos a tu BD o API.
    val productos = listOf(
        Triple("Camiseta Negra Classic", R.drawable.camiseta1, "Clásica"),
        Triple("Camiseta Premium Blue", R.drawable.camiseta2, "Urbana"),
        Triple("Camiseta Samurai", R.drawable.camiseta3, "Exclusiva"),
        Triple("Camiseta Arte Moderno", R.drawable.camiseta4, "Clásica")
    )

    val filtrados = productos.filter { it.third == nombre }

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            text = "Colección: $nombre",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(filtrados.size) { index ->
                val (titulo, imagen, _) = filtrados[index]

                Column(modifier = Modifier.padding(bottom = 20.dp)) {

                    Image(
                        painter = painterResource(id = imagen),
                        contentDescription = titulo,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                            .clip(RoundedCornerShape(18.dp)),
                        contentScale = ContentScale.Crop
                    )

                    Text(
                        text = titulo,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }
    }
}


