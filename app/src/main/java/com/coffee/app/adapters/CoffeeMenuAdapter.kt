package com.coffee.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.coffee.app.R
import com.coffee.app.models.CoffeeItem

/**
 * RecyclerView Adapter for displaying the coffee menu list.
 * Each row shows the coffee emoji, name, description, price, and an "Add to Cart" button.
 *
 * @param coffeeList List of CoffeeItem objects to display
 * @param onAddToCart Lambda callback triggered when "Add to Cart" is clicked
 */
class CoffeeMenuAdapter(
    private val coffeeList: List<CoffeeItem>,
    private val onAddToCart: (CoffeeItem) -> Unit
) : RecyclerView.Adapter<CoffeeMenuAdapter.CoffeeViewHolder>() {

    /**
     * ViewHolder holds references to all views in a single list row.
     * Using ViewHolder pattern avoids repeated findViewById() calls.
     */
    inner class CoffeeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvEmoji: TextView = itemView.findViewById(R.id.tvCoffeeEmoji)
        val tvName: TextView = itemView.findViewById(R.id.tvCoffeeName)
        val tvDescription: TextView = itemView.findViewById(R.id.tvCoffeeDescription)
        val tvPrice: TextView = itemView.findViewById(R.id.tvCoffeePrice)
        val btnAddToCart: Button = itemView.findViewById(R.id.btnAddToCart)
    }

    // Called when RecyclerView needs a new ViewHolder (inflates the row layout)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CoffeeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_coffee_menu, parent, false)
        return CoffeeViewHolder(view)
    }

    // Called to bind data to a ViewHolder at a specific position
    override fun onBindViewHolder(holder: CoffeeViewHolder, position: Int) {
        val coffee = coffeeList[position]

        // Set data from CoffeeItem into the views
        holder.tvEmoji.text = coffee.emoji
        holder.tvName.text = coffee.name
        holder.tvDescription.text = coffee.description
        holder.tvPrice.text = "₹${String.format("%.2f", coffee.price)}"

        // When "Add to Cart" is clicked, invoke the callback with this coffee item
        holder.btnAddToCart.setOnClickListener {
            onAddToCart(coffee)
        }
    }

    // Returns total number of items in the list
    override fun getItemCount(): Int = coffeeList.size
}
