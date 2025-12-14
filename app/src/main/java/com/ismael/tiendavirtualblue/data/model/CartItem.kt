package com.ismael.tiendavirtualblue.data.model

data class CartItem(
    val product: Product,
    var quantity: Int = 1
)
