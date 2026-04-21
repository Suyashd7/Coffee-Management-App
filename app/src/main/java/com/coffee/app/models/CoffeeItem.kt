package com.coffee.app.models

/**
 * Data class representing a coffee item in the menu.
 * @param id Unique identifier for the coffee item
 * @param name Name of the coffee (e.g., "Espresso")
 * @param price Price of the coffee in INR
 * @param description Short description of the coffee
 * @param emoji Emoji icon to visually represent the coffee
 */
data class CoffeeItem(
    val id: Int,
    val name: String,
    val price: Double,
    val description: String,
    val emoji: String
)
