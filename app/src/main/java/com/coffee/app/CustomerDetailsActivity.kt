package com.coffee.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

/**
 * CustomerDetailsActivity — Customer Information Screen.
 *
 * Collects the customer's name and phone number before placing the order.
 * Input validation is done before proceeding to the Order Summary screen.
 *
 * Navigation: CustomerDetailsActivity → OrderSummaryActivity
 */
class CustomerDetailsActivity : AppCompatActivity() {

    private lateinit var etName: TextInputEditText
    private lateinit var etPhone: TextInputEditText
    private lateinit var tilName: TextInputLayout
    private lateinit var tilPhone: TextInputLayout
    private lateinit var btnContinue: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_customer_details)

        supportActionBar?.title = "👤 Your Details"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Initialize views
        etName = findViewById(R.id.etCustomerName)
        etPhone = findViewById(R.id.etCustomerPhone)
        tilName = findViewById(R.id.tilCustomerName)
        tilPhone = findViewById(R.id.tilCustomerPhone)
        btnContinue = findViewById(R.id.btnContinueToSummary)

        btnContinue.setOnClickListener {
            // Get trimmed input values
            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()

            // Validate inputs before proceeding
            if (validateInputs(name, phone)) {
                // Pass customer details to Order Summary via Intent extras
                val intent = Intent(this, OrderSummaryActivity::class.java).apply {
                    putExtra("CUSTOMER_NAME", name)
                    putExtra("CUSTOMER_PHONE", phone)
                }
                startActivity(intent)
            }
        }
    }

    /**
     * Validates name and phone number inputs.
     * Sets error messages on the TextInputLayouts if validation fails.
     * @return true if all inputs are valid, false otherwise
     */
    private fun validateInputs(name: String, phone: String): Boolean {
        var isValid = true

        // Validate name — must not be blank
        if (name.isEmpty()) {
            tilName.error = "Please enter your name"
            isValid = false
        } else {
            tilName.error = null // Clear error if valid
        }

        // Validate phone — must be exactly 10 digits
        if (phone.isEmpty()) {
            tilPhone.error = "Please enter your phone number"
            isValid = false
        } else if (phone.length != 10 || !phone.all { it.isDigit() }) {
            tilPhone.error = "Enter a valid 10-digit phone number"
            isValid = false
        } else {
            tilPhone.error = null // Clear error if valid
        }

        return isValid
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
