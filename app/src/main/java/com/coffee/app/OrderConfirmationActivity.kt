package com.coffee.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/**
 * OrderConfirmationActivity — Order Success Screen.
 *
 * Shown after the order is successfully placed.
 * Displays a success message, the customer name, and the total bill.
 * A "Back to Menu" button resets the flow back to MainActivity.
 *
 * Note: CartManager is already cleared by the time we reach this screen.
 */
class OrderConfirmationActivity : AppCompatActivity() {

    private lateinit var tvSuccessMessage: TextView
    private lateinit var tvConfirmCustomerName: TextView
    private lateinit var tvConfirmTotal: TextView
    private lateinit var tvOrderId: TextView
    private lateinit var btnBackToMenu: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_confirmation)

        // No back arrow here — order is done, user should start fresh
        supportActionBar?.title = "✅ Order Confirmed"

        // Retrieve data passed from OrderSummaryActivity
        val customerName = intent.getStringExtra("CUSTOMER_NAME") ?: "Guest"
        val orderTotal = intent.getDoubleExtra("ORDER_TOTAL", 0.0)

        // Initialize views
        tvSuccessMessage = findViewById(R.id.tvSuccessMessage)
        tvConfirmCustomerName = findViewById(R.id.tvConfirmCustomerName)
        tvConfirmTotal = findViewById(R.id.tvConfirmTotal)
        tvOrderId = findViewById(R.id.tvOrderId)
        btnBackToMenu = findViewById(R.id.btnBackToMenu)

        // Generate a simple random order ID for display purposes
        val orderId = "ORD${(100000..999999).random()}"

        // Populate views with order confirmation details
        tvSuccessMessage.text = "🎉 Thank you, $customerName!"
        tvConfirmCustomerName.text = "Customer: $customerName"
        tvConfirmTotal.text = "Amount Paid: ₹${String.format("%.2f", orderTotal)}"
        tvOrderId.text = "Order ID: $orderId"

        // "Back to Menu" restarts the app from MainActivity
        btnBackToMenu.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            // Clear the activity stack so pressing back doesn't go to order/cart screens
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
