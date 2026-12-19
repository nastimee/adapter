package com.example.shop

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 3 экземпляра через listOf(Product(...))
        val products = listOf(
            Product(1, "Coffee gear", "Pour-over starter kit",
                "Everything you need to brew a clean, balanced cup at home", "\$48", 3, R.drawable.coffee1),
            Product(2, "Tableware", "Latte cup with saucer",
                "Ceramic cup for your favorite latte art", "\$15", 2, R.drawable.coffee2),
            Product(3, "Coffee", "Arabica beans 1 kg",
                "Medium roast, notes of chocolate and nuts", "\$25", 1, R.drawable.coffee3)
        )

        val recyclerView = findViewById<RecyclerView>(R.id.rvProducts)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ProductAdapter(products)
    }
}
