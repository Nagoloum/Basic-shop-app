package com.example.jetpackcompose.data

data class Bien(
    val id: Int,
    val titre: String,
    val description: String,
    val prix: Double,
    val urlImage: String,
    val adresse: String = ""
) {
    fun prixFormatte(): String =
        "%.0f €".format(prix).replace(".", " ")
}

val listeBiens = listOf(
    Bien(
        id = 1,
        titre = "Appartement T3 Centre Ville",
        description = "70m², 2 chambres, cuisine équipée, balcon.",
        prix = 250000.0,
        urlImage = "https://images.unsplash.com/photo-1564013799919-ab600027ffc6?w=400",
        adresse = "12 Rue de la République, Paris"
    ),
    Bien(
        id = 2,
        titre = "Maison 4 pièces avec jardin",
        description = "120m², 3 chambres, garage, terrasse.",
        prix = 450000.0,
        urlImage = "https://images.unsplash.com/photo-1570129477492-45c003edd2be?w=400",
        adresse = "25 Avenue des Tilleuls, Lyon"
    )
)