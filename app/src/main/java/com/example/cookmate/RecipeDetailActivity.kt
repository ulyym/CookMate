package com.example.cookmate

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RecipeDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipe_detail)

        val btnBackDetail = findViewById<TextView>(R.id.btnBackDetail)
        val tvDetailBigIcon = findViewById<TextView>(R.id.tvDetailBigIcon)
        val tvDetailName = findViewById<TextView>(R.id.tvDetailName)
        val tvDetailInfo = findViewById<TextView>(R.id.tvDetailInfo)
        val tvIngredientsList = findViewById<TextView>(R.id.tvIngredientsList)
        val tvSteps = findViewById<TextView>(R.id.tvSteps)
        val btnAddToShopping = findViewById<Button>(R.id.btnAddToShopping)

        val recipeName = intent.getStringExtra("RECIPE_NAME") ?: ""
        val recipeIcon = intent.getStringExtra("RECIPE_ICON") ?: "🍳"
        val recipeTime = intent.getStringExtra("RECIPE_TIME") ?: ""
        val recipeKcal = intent.getStringExtra("RECIPE_KCAL") ?: ""
        val selectedProducts = intent.getStringArrayListExtra("SELECTED_PRODUCTS") ?: arrayListOf()

        tvDetailName.text = recipeName
        tvDetailBigIcon.text = recipeIcon
        tvDetailInfo.text = "⏱ $recipeTime  •  🔥 $recipeKcal"

        when (recipeName) {
            "Омлет" -> {
                tvIngredientsList.text = "🥚 Яйца — 3 шт\n🥛 Молоко — 50 мл\n🧀 Сыр — 30 г\n🧈 Масло — 10 г\n\n🧂 Соль, перец — по вкусу"
                tvSteps.text = "1. Взбейте яйца с молоком, солью и перцем до однородной массы.\n\n2. Разогрейте сковороду с маслом на среднем огне.\n\n3. Вылейте яичную смесь, посыпьте тертым сыром.\n\n4. Готовьте под крышкой 3-4 минуты до полного застывания."
            }
            "Паста с курицей" -> {
                tvIngredientsList.text = "🍗 Курица — 200 г\n🍝 Макароны — 150 г\n🧀 Сыр — 50 г\n🧈 Масло — 20 г\n\n🧂 Специи — по вкусу"
                tvSteps.text = "1. Отварите макароны в подсоленной воде согласно инструкции.\n\n2. Нарежьте курицу кусочками и обжарьте на масле до золотистого цвета.\n\n3. Добавьте макароны к курице, прогрейте вместе 2 минуты.\n\n4. Посыпьте тертым сыром перед подачей."
            }
            "Сырники" -> {
                tvIngredientsList.text = "🍶 Творог — 200 г\n🥚 Яйца — 1 шт\n🌾 Мука — 3 ст. л.\n\n🍬 Сахар — по вкусу"
                tvSteps.text = "1. Тщательно смешайте творог, яйцо, сахар и 2 ложки муки.\n\n2. Сформируйте небольшие шайбочки и обваляйте их в оставшейся муке.\n\n3. Разогрейте сковороду с маслом.\n\n4. Обжаривайте сырники по 2-3 минуты с каждой стороны до румяной корочки."
            }
            "Жареная картошка" -> {
                tvIngredientsList.text = "🥔 Картофель — 500 г\n🧅 Лук — 1 шт\n🧈 Масло — 30 г\n\n🧂 Соль, укроп — по вкусу"
                tvSteps.text = "1. Нарежьте картофель тонкой соломкой, лук — полукольцами.\n\n2. Промойте картофель водой и хорошо обсушите.\n\n3. Разогрейте масло на сковороде, выложите картофель.\n\n4. Жарьте на среднем огне 15-20 минут, помешивая. За 5 минут до готовности добавьте лук и посолите."
            }
            "Салат" -> {
                tvIngredientsList.text = "🍅 Помидор — 2 шт\n🧅 Лук — 1 шт\n\n🧂 Соль, масло — по вкусу"
                tvSteps.text = "1. Нарежьте помидоры дольками, лук — тонкими кольцами.\n\n2. Сложите овощи в салатник.\n\n3. Посолите, заправьте маслом и аккуратно перемешайте."
            }
        }

        btnBackDetail.setOnClickListener {
            finish()
        }

        btnAddToShopping.setOnClickListener {
            val missingItems = mutableListOf<String>()

            when (recipeName) {
                "Омлет" -> missingItems.addAll(listOf("Яйца", "Молоко", "Сыр", "Масло"))
                "Паста с курицей" -> missingItems.addAll(listOf("Курица", "Макароны", "Масло", "Сыр"))
                "Сырники" -> missingItems.addAll(listOf("Творог", "Яйца", "Мука"))
                "Жареная картошка" -> missingItems.addAll(listOf("Картофель", "Лук", "Масло"))
                "Салат" -> missingItems.addAll(listOf("Помидор", "Лук"))
            }

            missingItems.removeAll(selectedProducts.toSet())

            if (missingItems.isEmpty()) {
                Toast.makeText(this, "У тебя всё есть для этого рецепта!", Toast.LENGTH_SHORT).show()
            } else {
                ShoppingListActivity.shoppingItems.addAll(missingItems)
                Toast.makeText(this, "Добавлено в покупки: ${missingItems.size} шт.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}