package com.ismael.tiendavirtualblue.ui.viewmodels

import androidx.lifecycle.ViewModel
import com.ismael.tiendavirtualblue.data.model.CartItem
import com.ismael.tiendavirtualblue.data.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


class CartViewModel : ViewModel() {

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    private val _totalPrice = MutableStateFlow(0.0)
    val totalPrice: StateFlow<Double> = _totalPrice.asStateFlow()

    // ✅ AGREGAR PRODUCTO
    fun addProduct(product: Product) {
        val currentList = _cartItems.value.toMutableList()
        val existingItem = currentList.find { it.product.id == product.id }

        if (existingItem != null) {
            existingItem.quantity += 1
        } else {
            currentList.add(CartItem(product = product))
        }

        _cartItems.value = currentList
        calculateTotal()
    }

    // ✅ ELIMINAR PRODUCTO
    fun removeProduct(product: Product) {
        val newList = _cartItems.value.filter { it.product.id != product.id }
        _cartItems.value = newList
        calculateTotal()
    }

    // ✅ DISMINUIR CANTIDAD
    fun decreaseProduct(product: Product) {
        val currentList = _cartItems.value.toMutableList()
        val item = currentList.find { it.product.id == product.id }

        item?.let {
            if (it.quantity > 1) {
                it.quantity -= 1
            } else {
                currentList.remove(it)
            }
        }

        _cartItems.value = currentList
        calculateTotal()
    }

    // ✅ VACIAR CARRITO
    fun clearCart() {
        _cartItems.value = emptyList()
        calculateTotal()
    }

    // ✅ CALCULAR TOTAL
    private fun calculateTotal() {
        _totalPrice.value = _cartItems.value.sumOf { it.product.price * it.quantity }
    }
}
