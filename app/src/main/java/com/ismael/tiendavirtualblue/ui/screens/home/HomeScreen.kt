package com.ismael.tiendavirtualblue.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.ismael.tiendavirtualblue.R
import com.ismael.tiendavirtualblue.ui.navigation.AppScreens

@Composable
fun HomeScreen(navController: NavHostController) {

    val categorias = listOf(
        "Camisetas",
        "Gorras",
        "Sudaderas",
        "Accesorios"
    )

    val destacadosImgs = listOf(
        R.drawable.camiseta1,
        R.drawable.camiseta2,
        R.drawable.camiseta3,
        R.drawable.camiseta4
    )

    val destacadosNombres = listOf(
        "Camiseta Oversize Negra",
        "Camiseta Anime Blanca",
        "Camiseta Deportiva Azul",
        "Camiseta Streetwear Roja"
    )

    val colecciones = listOf(
        "Colección Clásica",
        "Colección Urbana",
        "Colección Exclusiva"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A))
            .verticalScroll(rememberScrollState())
            .padding(bottom = 20.dp)
    ) {

        // ------------------ BANNER ---------------------
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .height(190.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xAA0EA5A0),
                            Color(0x33000000)
                        )
                    )
                )
        ) {

            Image(
                painter = painterResource(id = R.drawable.banner_promo),
                contentDescription = "Banner promoción",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Nuevas Camisetas 2025",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Estilos únicos y gran calidad",
                    color = Color(0xFFE2E8F0),
                    fontSize = 16.sp
                )
            }
        }

        // ------------------ CATEGORÍAS ---------------------
        Text(
            text = "Categorías",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
        )

        LazyRow(contentPadding = PaddingValues(horizontal = 16.dp)) {
            items(categorias) { cat ->
                Box(
                    modifier = Modifier
                        .padding(end = 12.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFF1E293B))
                        .padding(vertical = 14.dp, horizontal = 24.dp)
                ) {
                    Text(text = cat, color = Color.White)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ------------------ DESTACADOS ---------------------
        Text(
            text = "Destacados",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
        )

        LazyRow(contentPadding = PaddingValues(horizontal = 16.dp)) {
            items(destacadosImgs.indices.toList()) { index ->
                Column(
                    modifier = Modifier
                        .width(160.dp)
                        .padding(end = 16.dp)
                ) {

                    Image(
                        painter = painterResource(id = destacadosImgs[index]),
                        contentDescription = destacadosNombres[index],
                        modifier = Modifier
                            .height(160.dp)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp)),
                        contentScale = ContentScale.Crop
                    )

                    Text(
                        text = destacadosNombres[index],
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ------------------ COLECCIONES ---------------------
        Text(
            text = "Colecciones",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
        )

        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            colecciones.forEach { col ->

                val ruta = AppScreens.Coleccion.crearRuta(col)

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFF475569))
                        .clickable { navController.navigate(ruta) }
                        .padding(20.dp)
                ) {
                    Text(
                        text = col,
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}
