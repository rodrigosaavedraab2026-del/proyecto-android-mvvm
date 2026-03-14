package com.example.implementacindeaplicacinandroidnativaconcontroldeversioneskotlinciclodevidamvvm.model

import java.io.Serializable

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val imageRes: Int // Cambiado de imageUrl a imageRes
) : Serializable