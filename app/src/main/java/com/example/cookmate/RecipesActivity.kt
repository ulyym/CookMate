package com.example.cookmate

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RecipesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipes)

        val rvRecipes = findViewById<RecyclerView>(R.id.rvRecipes)
        val tvCount = findViewById<TextView>(R.id.tvRecipesCount)
        val btnBack = findViewById<TextView>(R.id.btnBack)

        val selectedProducts = intent.getStringArrayListExtra("SELECTED_PRODUCTS") ?: arrayListOf()

        val allRecipes = listOf(
            Recipe("Омлет", "🍳", "10 мин", "250 ккал", listOf("Яйца", "Молоко", "Сыр", "Масло")),
            Recipe("Паста с курицей", "🍝", "20 мин", "480 ккал", listOf("Курица", "Макароны", "Масло", "Сыр")),
            Recipe("Сырники", "🥞", "15 мин", "320 ккал", listOf("Творог", "Яйца", "Мука")),
            Recipe("Жареная картошка", "🍟", "25 мин", "350 ккал", listOf("Картофель", "Лук", "Масло")),
            Recipe("Салат", "🥗", "5 мин", "150 ккал", listOf("Помидор", "Лук"))
        )

        val filteredRecipes = allRecipes.filter { recipe ->
            val matchCount = recipe.ingredients.count { it in selectedProducts }
            matchCount >= 2
        }

        tvCount.text = "Найдено рецептов: ${filteredRecipes.size}"

        rvRecipes.layoutManager = LinearLayoutManager(this)
        rvRecipes.adapter = RecipeAdapter(filteredRecipes) { recipe ->
            val intent = Intent(this, RecipeDetailActivity::class.java)
            intent.putExtra("RECIPE_NAME", recipe.name)
            intent.putExtra("RECIPE_ICON", recipe.icon)
            intent.putExtra("RECIPE_TIME", recipe.time)
            intent.putExtra("RECIPE_KCAL", recipe.kcal)
            intent.putStringArrayListExtra("SELECTED_PRODUCTS", selectedProducts)
            startActivity(intent)
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}

data class Recipe(
    val name: String,
    val icon: String,
    val time: String,
    val kcal: String,
    val ingredients: List<String>
)