package com.example.loginext_casestudy.network

import com.example.loginext_casestudy.model.ApiResponse
import retrofit2.http.GET

interface ApiService {
    @GET("v1/0c5d380f-972a-44c9-bd11-ca5azf154019")
    suspend fun getHomeData(): ApiResponse
}