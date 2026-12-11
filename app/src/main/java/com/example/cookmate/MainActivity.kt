package com.example.cookmate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private val selectedProducts = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvProducts = findViewById<RecyclerView>(R.id.rvProducts)
        val btnFindRecipes = findViewById<Button>(R.id.btnFindRecipes)
        val btnGoToShopping = findViewById<MaterialButton>(R.id.btnGoToShopping)

        val products = listOf(
            Product("Яйца", "🥚"),
            Product("Молоко", "🥛"),
            Product("Сыр", "🧀"),
            Product("Творог", "🍶"),
            Product("Помидор", "🍅"),
            Product("Курица", "🍗"),
            Product("Мука", "🌾"),
            Product("Макароны", "🍝"),
            Product("Картофель", "🥔"),
            Product("Лук", "🧅"),
            Product("Масло", "🧈")
        )

        rvProducts.layoutManager = GridLayoutManager(this, 3)
        rvProducts.adapter = ProductAdapter(products) { productName, isSelected ->
            if (isSelected) {
                selectedProducts.add(productName)
            } else {
                selectedProducts.remove(productName)
            }
        }

        btnFindRecipes.setOnClickListener {
            val intent = Intent(this, RecipesActivity::class.java)
            intent.putStringArrayListExtra("SELECTED_PRODUCTS", ArrayList(selectedProducts))
            startActivity(intent)
        }

        btnGoToShopping.setOnClickListener {
            val intent = Intent(this, ShoppingListActivity::class.java)
            startActivity(intent)
        }
    }
}

data class Product(val name: String, val icon: String)