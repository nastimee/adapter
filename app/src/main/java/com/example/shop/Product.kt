package com.example.shop

// Модель товара (7 полей)
data class Product(
    val id: Int,
    val category: String,
    val title: String,
    val desc: String,
    val price: String,
    val itemsCount: Int,
    val img: Int
)
