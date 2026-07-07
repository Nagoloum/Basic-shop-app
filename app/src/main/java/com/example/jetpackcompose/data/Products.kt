package com.example.jetpackcompose.data

import androidx.annotation.DrawableRes
import com.example.jetpackcompose.R

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    @DrawableRes val imageRes: Int
) {
    fun formattedPrice(): String {
        return "%.2f €".format(price)
    }
}

val productList = listOf(
    Product(
        id = 1,
        title = "Casque Airpods Max",
        price = 399.99,
        description = "Un casque sans fil élégant avec réduction de bruit, autonomie longue durée et son immersif pour écouter votre musique partout.",
        imageRes = R.drawable.headset
        ),
    Product(
        id = 2,
        title = "Montre Connectée Apple Watch",
        price = 199.99,
        description = "Une montre connectée moderne pour suivre votre activité physique, vos notifications, votre fréquence cardiaque et vos objectifs quotidiens.",
        imageRes = R.drawable.watch
    ),
    Product(
        id = 3,
        title = "Sac à Dos Louboutin",
        price = 259.90,
        description = "Un sac à dos pratique, résistant et stylé, idéal pour les cours, le travail ou les déplacements quotidiens.",
        imageRes = R.drawable.bag
    ),
    Product(
        id = 4,
        title = "Sneakers Adidas",
        price = 99.99,
        description = "Des chaussures confortables au design moderne, parfaites pour un usage quotidien avec une tenue casual.",
        imageRes = R.drawable.shoes
    )
)