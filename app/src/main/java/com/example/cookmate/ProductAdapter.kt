package com.example.cookmate

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class ProductAdapter(
    private val productList: List<Product>,
    private val onProductSelected: (String, Boolean) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: MaterialCardView = itemView.findViewById(R.id.cardProduct)
        val tvIcon: TextView = itemView.findViewById(R.id.tvProductIcon)
        val tvName: TextView = itemView.findViewById(R.id.tvProductName)
        var isSelected = false
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]
        holder.tvIcon.text = product.icon
        holder.tvName.text = product.name

        if (holder.isSelected) {
            holder.card.setCardBackgroundColor(Color.parseColor("#FFD6B0"))
            holder.card.strokeColor = Color.parseColor("#FF8A3D")
        } else {
            holder.card.setCardBackgroundColor(Color.parseColor("#FFFFFF"))
            holder.card.strokeColor = Color.parseColor("#FFD6B0")
        }

        holder.card.setOnClickListener {
            holder.isSelected = !holder.isSelected

            if (holder.isSelected) {
                holder.card.setCardBackgroundColor(Color.parseColor("#FFD6B0"))
                holder.card.strokeColor = Color.parseColor("#FF8A3D")
            } else {
                holder.card.setCardBackgroundColor(Color.parseColor("#FFFFFF"))
                holder.card.strokeColor = Color.parseColor("#FFD6B0")
            }

            onProductSelected(product.name, holder.isSelected)
        }
    }

    override fun getItemCount() = productList.size
}