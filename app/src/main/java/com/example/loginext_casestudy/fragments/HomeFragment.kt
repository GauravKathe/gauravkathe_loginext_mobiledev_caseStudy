package com.example.loginext_casestudy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.loginext_casestudy.adapters.CategoryAdapter
import com.example.loginext_casestudy.adapters.CollectionAdapter
import com.example.loginext_casestudy.adapters.RestaurantAdapter
import com.example.loginext_casestudy.databinding.FragmentHomeBinding
import com.example.loginext_casestudy.model.ApiResponse

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var collectionAdapter: CollectionAdapter
    private lateinit var restaurantAdapter: RestaurantAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupAdapters()
        // Mock data - replace with actual API call
        val mockData = ApiResponse(
            categories = listOf(),
            collections = listOf(),
            restaurants = listOf(),
            vouchers = 5
        )
        updateUI(mockData)
    }

    private fun setupAdapters() {
        categoryAdapter = CategoryAdapter()
        binding.rvCategories.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = categoryAdapter
        }

        collectionAdapter = CollectionAdapter()
        binding.rvCollections.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = collectionAdapter
        }

        restaurantAdapter = RestaurantAdapter()
        binding.rvRestaurants.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = restaurantAdapter
        }
    }

    private fun updateUI(data: ApiResponse) {
        binding.tvVoucherCount.text = "You have ${data.vouchers} voucher here"
        categoryAdapter.submitList(data.categories)
        collectionAdapter.submitList(data.collections)
        restaurantAdapter.submitList(data.restaurants)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}