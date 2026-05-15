package com.example.marketsiswa.model

data class MarketCategory(
    val id: String,
    val name: String,
    val icon: String
)

data class MarketProduct(
    val id: String,
    val name: String,
    val category: String,
    val price: String,
    val rating: Double,
    val imageLabel: String,
    val description: String,
    val isFavorite: Boolean = false
)

data class MarketCartItem(
    val product: MarketProduct,
    val quantity: Int
)