package com.example.marketsiswa.data

import com.example.marketsiswa.model.MarketCategory
import com.example.marketsiswa.model.MarketCartItem
import com.example.marketsiswa.model.MarketProduct

object MockMarketData {
    val categories = listOf(
        MarketCategory(id = "cat_all", name = "Semua", icon = "◉"),
        MarketCategory(id = "cat_1", name = "Bunga", icon = "❀"),
        MarketCategory(id = "cat_2", name = "Kado", icon = "⬜"),
        MarketCategory(id = "cat_3", name = "Cokelat", icon = "◼"),
        MarketCategory(id = "cat_4", name = "Paket", icon = "⬛")
    )

    val featuredProducts = listOf(
        MarketProduct(
            id = "prod_1",
            name = "Paket Kejutan Pink",
            category = "Kado",
            price = "Rp39.000",
            rating = 4.8,
            imageLabel = "Kado",
            description = "Paket kado bernuansa pink yang cocok untuk hadiah ulang tahun, acara kelas, atau kejutan sederhana di sekolah."
        ),
        MarketProduct(
            id = "prod_2",
            name = "Keranjang Bunga",
            category = "Bunga",
            price = "Rp27.000",
            rating = 4.7,
            imageLabel = "Bunga",
            description = "Keranjang bunga cerah untuk hadiah guru, acara perpisahan kelas, atau momen apresiasi di sekolah."
        ),
        MarketProduct(
            id = "prod_3",
            name = "Paket Cokelat",
            category = "Cokelat",
            price = "Rp24.000",
            rating = 4.9,
            imageLabel = "Cokelat",
            description = "Paket cokelat praktis untuk hadiah teman sekelas, kakak kelas, atau kegiatan sekolah."
        ),
        MarketProduct(
            id = "prod_4",
            name = "Paket Parcel",
            category = "Paket",
            price = "Rp52.000",
            rating = 4.6,
            imageLabel = "Parcel",
            description = "Parcel rapi untuk hadiah acara sekolah, lomba, atau pemberian ke wali kelas."
        )
    )

    val cartItems = listOf(
        MarketCartItem(product = featuredProducts[0], quantity = 1),
        MarketCartItem(product = featuredProducts[1], quantity = 2)
    )

    fun productById(productId: String) = featuredProducts.firstOrNull { it.id == productId }
}