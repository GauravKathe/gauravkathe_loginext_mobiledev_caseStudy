package com.example.loginext_casestudy.model

data class ApiResponse(
    val categories: List<Category>,
    val collections: List<Collection>,
    val restaurants: List<Restaurant>,
    val vouchers: Int
)

data class Category(
    val id: String,
    val name: String,
    val imageUrl: String
)

data class Collection(
    val id: String,
    val name: String,
    val imageUrl: String
)