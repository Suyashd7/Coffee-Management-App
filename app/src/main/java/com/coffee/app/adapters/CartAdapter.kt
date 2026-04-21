package com.coffee.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.coffee.app.R
import com.coffee.app.models.CartItem

/**
 * RecyclerView Adapter for displaying the cart items.
 * Each row shows the item name, quantity controls (+/-), price, and a remove button.
 *
 * @param cartItems Mutable list of CartItem objects (mutable because we update inline)
 * @param onIncrease Lambda called when '+' is tapped
 * @param onDecrease Lambda called when '-' is tapped
 * @param onRemove Lambda called when remove/delete is tapped
 */
class CartAdapter(
    private val cartItems: MutableList<CartItem>,
    private val onIncrease: (CartItem, Int) -> Unit,
    private val onDecrease: (CartItem, Int) -> Unit,
    private val onRemove: (CartItem, Int) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    /**
     * ViewHolder for a single cart row.
     */
    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvCartItemName)
        val tvPrice: TextView = itemView.findViewById(R.id.tvCartItemPrice)
        val tvQuantity: TextView = itemView.findViewById(R.id.tvCartItemQuantity)
        val btnIncrease: ImageButton = itemView.findViewById(R.id.btnIncrease)
        val btnDecrease: ImageButton = itemView.findViewById(R.id.btnDecrease)
        val btnRemove: ImageButton = itemView.findViewById(R.id.btnRemoveItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = cartItems[position]

        // Bind data to views
        holder.tvName.text = cartItem.coffeeItem.name
        holder.tvQuantity.text = cartItem.quantity.toString()
        holder.tvPrice.text = "₹${String.format("%.2f", cartItem.totalPrice())}"

        // Increase quantity button
        holder.btnIncrease.setOnClickListener {
            onIncrease(cartItem, holder.adapterPosition)
        }

        // Decrease quantity button (removes if qty reaches 0)
        holder.btnDecrease.setOnClickListener {
            onDecrease(cartItem, holder.adapterPosition)
        }

        // Remove item completely from cart
        holder.btnRemove.setOnClickListener {
            onRemove(cartItem, holder.adapterPosition)
        }
    }

    override fun getItemCount(): Int = cartItems.size

    /**
     * Updates the adapter's data and refreshes the list.
     * Call this after any cart modifications.
     */
    fun updateData(newItems: List<CartItem>) {
        cartItems.clear()
        cartItems.addAll(newItems)
        notifyDataSetChanged()
    }
}
