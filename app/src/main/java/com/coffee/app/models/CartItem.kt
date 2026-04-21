package com.coffee.app.models

/**
 * Data class representing an item in the shopping cart.
 * @param coffeeItem The coffee item being ordered
 * @param quantity Number of units added to cart
 */
data class CartItem(
    val coffeeItem: CoffeeItem,
    var quantity: Int = 1
) {
    /**
     * Calculates the total price for this cart item (price × quantity)
     */
    fun totalPrice(): Double = coffeeItem.price * quantity
}
