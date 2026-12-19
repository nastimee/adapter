package com.example.shop

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

// Кастомный адаптер для RecyclerView под модель Product
class ProductAdapter(private val items: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.ivImg)
        val category: TextView = view.findViewById(R.id.tvCategory)
        val title: TextView = view.findViewById(R.id.tvTitle)
        val price: TextView = view.findViewById(R.id.tvPrice)
        val desc: TextView = view.findViewById(R.id.tvDesc)
        val itemsCount: TextView = view.findViewById(R.id.tvItemsCount)
        val btnAdd: MaterialButton = view.findViewById(R.id.btnAdd)
        val star: ImageView = view.findViewById(R.id.ivStar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val p = items[position]
        holder.img.setImageResource(p.img)
        holder.category.text = p.category
        holder.title.text = p.title
        holder.price.text = p.price
        holder.desc.text = p.desc
        holder.itemsCount.text = "${p.itemsCount} items"

        holder.btnAdd.setOnClickListener {
            Toast.makeText(holder.itemView.context, "${p.title} добавлен в корзину", Toast.LENGTH_SHORT).show()
        }
        holder.star.setOnClickListener {
            Toast.makeText(holder.itemView.context, "В избранном: ${p.title}", Toast.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount(): Int = items.size
}
