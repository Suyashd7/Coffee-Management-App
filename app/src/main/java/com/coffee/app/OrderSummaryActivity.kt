package com.coffee.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.coffee.app.adapters.OrderSummaryAdapter
import com.coffee.app.utils.CartManager

/**
 * OrderSummaryActivity — Order Review Screen.
 *
 * Shows a read-only summary of the order with all selected items,
 * quantities, prices, and the final total. Also shows customer details.
 * A "Place Order" button finalizes the order.
 *
 * Navigation: OrderSummaryActivity → OrderConfirmationActivity
 */
class OrderSummaryActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var tvCustomerName: TextView
    private lateinit var tvCustomerPhone: TextView
    private lateinit var tvOrderTotal: TextView
    private lateinit var btnPlaceOrder: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_summary)

        supportActionBar?.title = "📋 Order Summary"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Retrieve customer details passed from CustomerDetailsActivity
        val customerName = intent.getStringExtra("CUSTOMER_NAME") ?: "Guest"
        val customerPhone = intent.getStringExtra("CUSTOMER_PHONE") ?: ""

        // Initialize views
        recyclerView = findViewById(R.id.rvOrderSummary)
        tvCustomerName = findViewById(R.id.tvSummaryCustomerName)
        tvCustomerPhone = findViewById(R.id.tvSummaryCustomerPhone)
        tvOrderTotal = findViewById(R.id.tvOrderTotal)
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder)

        // Display customer info
        tvCustomerName.text = "Name: $customerName"
        tvCustomerPhone.text = "Phone: $customerPhone"

        // Setup RecyclerView with read-only order summary adapter
        recyclerView.layoutManager = LinearLayoutManager(this)
        val cartItems = CartManager.getCartItems()
        recyclerView.adapter = OrderSummaryAdapter(cartItems)

        // Display formatted total
        val total = CartManager.getTotalPrice()
        tvOrderTotal.text = "Total: ₹${String.format("%.2f", total)}"

        // On "Place Order" — navigate to confirmation and clear the cart
        btnPlaceOrder.setOnClickListener {
            val intent = Intent(this, OrderConfirmationActivity::class.java).apply {
                putExtra("CUSTOMER_NAME", customerName)
                putExtra("ORDER_TOTAL", total)
            }

            // Clear the cart after placing the order
            CartManager.clearCart()

            // Start confirmation and clear back stack so user can't go back to cart
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
