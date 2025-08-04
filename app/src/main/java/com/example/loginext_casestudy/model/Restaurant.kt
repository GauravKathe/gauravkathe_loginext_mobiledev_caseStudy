package com.example.loginext_casestudy.model

data class Restaurant(
    val id: String,
    val name: String,
    val deliveryTime: String,
    val rating: String,
    val discount: String?,
    val category: String,
    val imageUrl: String
)