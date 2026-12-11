package com.example.cookmate

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ShoppingAdapter(
    private val items: MutableList<String>,
    private val onItemChecked: () -> Unit
) : RecyclerView.Adapter<ShoppingAdapter.ShoppingViewHolder>() {

    class ShoppingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cbItem: CheckBox = itemView.findViewById(R.id.cbItem)
        val tvItemName: TextView = itemView.findViewById(R.id.tvItemName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShoppingViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_shopping, parent, false)
        return ShoppingViewHolder(view)
    }

    override fun onBindViewHolder(holder: ShoppingViewHolder, position: Int) {
        val item = items[position]
        holder.tvItemName.text = item
        holder.cbItem.isChecked = false
        holder.tvItemName.paintFlags = 0

        holder.cbItem.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                holder.tvItemName.paintFlags = holder.tvItemName.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                holder.tvItemName.setTextColor(android.graphics.Color.GRAY)
                items.remove(item)
                notifyItemRemoved(position)
                notifyItemRangeChanged(position, items.size)
                onItemChecked()
            }
        }
    }

    override fun getItemCount() = items.size
}