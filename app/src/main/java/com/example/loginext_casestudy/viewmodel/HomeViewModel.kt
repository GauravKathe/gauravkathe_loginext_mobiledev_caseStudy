package com.example.loginext_casestudy.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.loginext_casestudy.model.ApiResponse
import com.example.loginext_casestudy.network.ApiService
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class HomeViewModel(private val apiService: ApiService) : ViewModel() {
    private val _homeData = MutableLiveData<ApiResponse>()
    val homeData: LiveData<ApiResponse> = _homeData

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun fetchHomeData() {
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val response = apiService.getHomeData()
                _homeData.value = response
                _isLoading.value = false
            } catch (e: Exception) {
                _error.value = e.message
                _isLoading.value = false
            }
        }
    }
}