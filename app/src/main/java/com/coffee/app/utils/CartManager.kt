package com.coffee.app.utils

import com.coffee.app.models.CartItem
import com.coffee.app.models.CoffeeItem

/**
 * Singleton object to manage cart state throughout the app.
 * Since we're keeping everything in-memory (no database/API),
 * this singleton holds the cart items for the entire app session.
 */
object CartManager {

    // In-memory list of cart items
    private val cartItems = mutableListOf<CartItem>()

    /**
     * Returns a copy of the current cart items list
     */
    fun getCartItems(): List<CartItem> = cartItems.toList()

    /**
     * Adds a coffee item to the cart.
     * If the item already exists, increases its quantity by 1.
     * @param coffeeItem The coffee item to add
     */
    fun addItem(coffeeItem: CoffeeItem) {
        val existingItem = cartItems.find { it.coffeeItem.id == coffeeItem.id }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartItems.add(CartItem(coffeeItem, 1))
        }
    }

    /**
     * Increases the quantity of a specific cart item by 1.
     * @param coffeeItemId The ID of the coffee item to increment
     */
    fun increaseQuantity(coffeeItemId: Int) {
        cartItems.find { it.coffeeItem.id == coffeeItemId }?.quantity++
    }

    /**
     * Decreases the quantity of a specific cart item by 1.
     * Removes the item from cart if quantity reaches 0.
     * @param coffeeItemId The ID of the coffee item to decrement
     */
    fun decreaseQuantity(coffeeItemId: Int) {
        val item = cartItems.find { it.coffeeItem.id == coffeeItemId }
        if (item != null) {
            if (item.quantity > 1) {
                item.quantity--
            } else {
                cartItems.remove(item)
            }
        }
    }

    /**
     * Removes an item completely from the cart.
     * @param coffeeItemId The ID of the coffee item to remove
     */
    fun removeItem(coffeeItemId: Int) {
        cartItems.removeAll { it.coffeeItem.id == coffeeItemId }
    }

    /**
     * Calculates the total price of all items in the cart.
     * @return Total price as a Double
     */
    fun getTotalPrice(): Double = cartItems.sumOf { it.totalPrice() }

    /**
     * Returns the total number of items (sum of quantities) in the cart.
     */
    fun getTotalItemCount(): Int = cartItems.sumOf { it.quantity }

    /**
     * Clears all items from the cart (used after order is placed).
     */
    fun clearCart() {
        cartItems.clear()
    }

    /**
     * Checks whether the cart is empty.
     */
    fun isEmpty(): Boolean = cartItems.isEmpty()
}
