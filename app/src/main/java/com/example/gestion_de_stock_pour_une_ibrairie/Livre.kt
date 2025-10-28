package com.example.gestion_de_stock_pour_une_ibrairie

data class Livre(
    val titre: String,
    val prix: Double,
    val imageUrl: String,
    val disponible: Boolean
)