package com.coffee.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.coffee.app.adapters.CoffeeMenuAdapter
import com.coffee.app.models.CoffeeItem
import com.coffee.app.utils.CartManager

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var btnViewCart: Button
    private lateinit var tvCartCount: TextView
    private lateinit var switchDarkMode: Switch

    private val coffeeMenu = listOf(
        CoffeeItem(1, "Espresso", 120.0, "Strong & bold shot of pure coffee", "☕"),
        CoffeeItem(2, "Latte", 180.0, "Smooth espresso with steamed milk", "🥛"),
        CoffeeItem(3, "Cappuccino", 160.0, "Equal parts espresso, milk & foam", "🫧"),
        CoffeeItem(4, "Americano", 140.0, "Espresso diluted with hot water", "💧"),
        CoffeeItem(5, "Mocha", 200.0, "Espresso with chocolate & milk", "🍫"),
        CoffeeItem(6, "Cold Brew", 220.0, "Slow-steeped chilled coffee", "🧊"),
        CoffeeItem(7, "Flat White", 190.0, "Velvety microfoam over espresso", "☁️"),
        CoffeeItem(8, "Macchiato", 150.0, "Espresso stained with milk foam", "🤎")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.rvCoffeeMenu)
        btnViewCart = findViewById(R.id.btnViewCart)
        tvCartCount = findViewById(R.id.tvCartCount)
        switchDarkMode = findViewById(R.id.switchDarkMode)

        supportActionBar?.title = "☕ Coffee Menu"

        recyclerView.layoutManager = LinearLayoutManager(this)

        val adapter = CoffeeMenuAdapter(coffeeMenu) { coffeeItem ->
            CartManager.addItem(coffeeItem)
            updateCartBadge()
            Toast.makeText(this, "${coffeeItem.name} added to cart!", Toast.LENGTH_SHORT).show()
        }
        recyclerView.adapter = adapter

        btnViewCart.setOnClickListener {
            if (CartManager.isEmpty()) {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show()
            } else {
                startActivity(Intent(this, CartActivity::class.java))
            }
        }

        val isNightMode = AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES
        switchDarkMode.isChecked = isNightMode

        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        updateCartBadge()
    }

    private fun updateCartBadge() {
        val count = CartManager.getTotalItemCount()
        tvCartCount.text = "🛒 Cart ($count)"
        btnViewCart.text = if (count > 0) "View Cart ($count items)" else "View Cart"
    }
}