package com.coffee.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.coffee.app.R
import com.coffee.app.models.CartItem

/**
 * Simple adapter to display the final order summary list.
 * Read-only — no edit controls, just shows name, qty, and price.
 *
 * @param cartItems List of CartItem to display in the summary
 */
class OrderSummaryAdapter(
    private val cartItems: List<CartItem>
) : RecyclerView.Adapter<OrderSummaryAdapter.SummaryViewHolder>() {

    inner class SummaryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvSummaryItemName)
        val tvQty: TextView = itemView.findViewById(R.id.tvSummaryItemQty)
        val tvPrice: TextView = itemView.findViewById(R.id.tvSummaryItemPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SummaryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order_summary, parent, false)
        return SummaryViewHolder(view)
    }

    override fun onBindViewHolder(holder: SummaryViewHolder, position: Int) {
        val item = cartItems[position]
        holder.tvName.text = item.coffeeItem.name
        holder.tvQty.text = "x${item.quantity}"
        holder.tvPrice.text = "₹${String.format("%.2f", item.totalPrice())}"
    }

    override fun getItemCount(): Int = cartItems.size
}
