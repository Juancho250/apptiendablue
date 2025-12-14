package com.ismael.tiendavirtualblue.ui.navigation

sealed class AppScreens(val route: String) {

    object Home : AppScreens("home")
    object Productos : AppScreens("productos")
    object Carrito : AppScreens("carrito")
    object Perfil : AppScreens("perfil")

    // Colecciones → recibe el nombre de la colección
    object Coleccion : AppScreens("coleccion/{nombre}") {
        fun crearRuta(nombre: String) = "coleccion/$nombre"
    }
    object ProductoDetalle : AppScreens("detalleProducto/{id}") {
        fun crearRuta(id: Int) = "detalleProducto/$id"
    }

}

