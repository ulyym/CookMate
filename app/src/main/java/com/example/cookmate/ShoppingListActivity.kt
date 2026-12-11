package com.example.cookmate

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ShoppingListActivity : AppCompatActivity() {

    companion object {
        val shoppingItems = mutableListOf<String>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shopping_list)

        val btnBack = findViewById<TextView>(R.id.btnBackShopping)
        val btnClear = findViewById<Button>(R.id.btnClearList)
        val rvShopping = findViewById<RecyclerView>(R.id.rvShoppingList)
        val tvEmpty = findViewById<TextView>(R.id.tvEmpty)

        if (shoppingItems.isEmpty()) {
            tvEmpty.visibility = View.VISIBLE
            rvShopping.visibility = View.GONE
            btnClear.visibility = View.GONE
        } else {
            tvEmpty.visibility = View.GONE
            rvShopping.visibility = View.VISIBLE
            btnClear.visibility = View.VISIBLE
        }

        rvShopping.layoutManager = LinearLayoutManager(this)
        rvShopping.adapter = ShoppingAdapter(shoppingItems) {
            if (shoppingItems.isEmpty()) {
                tvEmpty.visibility = View.VISIBLE
                rvShopping.visibility = View.GONE
                btnClear.visibility = View.GONE
            }
        }

        btnBack.setOnClickListener {
            finish()
        }

        btnClear.setOnClickListener {
            shoppingItems.clear()
            rvShopping.adapter?.notifyDataSetChanged()
            tvEmpty.visibility = View.VISIBLE
            rvShopping.visibility = View.GONE
            btnClear.visibility = View.GONE
        }
    }
}