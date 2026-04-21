package com.coffee.app

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.coffee.app.adapters.CartAdapter
import com.coffee.app.utils.CartManager

/**
 * CartActivity — The Shopping Cart Screen.
 *
 * Displays all items added to the cart, allows quantity changes,
 * item removal, and shows the running total price.
 *
 * Navigation: CartActivity → CustomerDetailsActivity
 */
class CartActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var tvTotalPrice: TextView
    private lateinit var btnProceed: Button
    private lateinit var tvEmptyCart: TextView
    private lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        // Enable the back arrow in the action bar
        supportActionBar?.title = "🛒 My Cart"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Initialize views
        recyclerView = findViewById(R.id.rvCartItems)
        tvTotalPrice = findViewById(R.id.tvTotalPrice)
        btnProceed = findViewById(R.id.btnProceedToCheckout)
        tvEmptyCart = findViewById(R.id.tvEmptyCart)

        // Setup RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Create a mutable copy of cart items for the adapter
        val cartItems = CartManager.getCartItems().toMutableList()

        // Initialize CartAdapter with callbacks for increase, decrease, and remove
        adapter = CartAdapter(
            cartItems,
            onIncrease = { cartItem, position ->
                // Increase quantity in CartManager and refresh UI
                CartManager.increaseQuantity(cartItem.coffeeItem.id)
                adapter.updateData(CartManager.getCartItems().toMutableList())
                updateTotal()
            },
            onDecrease = { cartItem, position ->
                // Decrease quantity (removes item if quantity hits 0)
                CartManager.decreaseQuantity(cartItem.coffeeItem.id)
                adapter.updateData(CartManager.getCartItems().toMutableList())
                updateTotal()
                checkEmptyCart()
            },
            onRemove = { cartItem, position ->
                // Remove item entirely from cart
                CartManager.removeItem(cartItem.coffeeItem.id)
                adapter.updateData(CartManager.getCartItems().toMutableList())
                updateTotal()
                checkEmptyCart()
                Toast.makeText(this, "${cartItem.coffeeItem.name} removed", Toast.LENGTH_SHORT).show()
            }
        )

        recyclerView.adapter = adapter

        // Show total and check for empty cart on initial load
        updateTotal()
        checkEmptyCart()

        // Navigate to customer details screen
        btnProceed.setOnClickListener {
            if (CartManager.isEmpty()) {
                Toast.makeText(this, "Cart is empty!", Toast.LENGTH_SHORT).show()
            } else {
                startActivity(Intent(this, CustomerDetailsActivity::class.java))
            }
        }
    }

    /**
     * Updates the total price TextView based on current CartManager state.
     */
    private fun updateTotal() {
        val total = CartManager.getTotalPrice()
        tvTotalPrice.text = "Total: ₹${String.format("%.2f", total)}"
    }

    /**
     * Shows/hides the empty cart message and the RecyclerView based on cart state.
     */
    private fun checkEmptyCart() {
        if (CartManager.isEmpty()) {
            recyclerView.visibility = View.GONE
            tvEmptyCart.visibility = View.VISIBLE
            btnProceed.isEnabled = false
        } else {
            recyclerView.visibility = View.VISIBLE
            tvEmptyCart.visibility = View.GONE
            btnProceed.isEnabled = true
        }
    }

    // Handle the back arrow press in action bar
    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
