package com.example.loginext_casestudy.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.loginext_casestudy.R
import com.example.loginext_casestudy.model.Restaurant

class RestaurantAdapter : RecyclerView.Adapter<RestaurantAdapter.RestaurantViewHolder>() {
    private var restaurants = listOf<Restaurant>()

    inner class RestaurantViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivRestaurant: ImageView = itemView.findViewById(R.id.ivRestaurant)
        val tvName: TextView = itemView.findViewById(R.id.tvRestaurantName)
        val tvTime: TextView = itemView.findViewById(R.id.tvDeliveryTime)
        val tvRating: TextView = itemView.findViewById(R.id.tvRating)
        val tvDiscount: TextView = itemView.findViewById(R.id.tvDiscount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RestaurantViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_restaurant, parent, false)
        return RestaurantViewHolder(view)
    }

    override fun onBindViewHolder(holder: RestaurantViewHolder, position: Int) {
        val restaurant = restaurants[position]
        holder.tvName.text = restaurant.name
        holder.tvTime.text = restaurant.deliveryTime
        holder.tvRating.text = restaurant.rating
        restaurant.discount?.let {
            holder.tvDiscount.text = it
            holder.tvDiscount.visibility = View.VISIBLE
        } ?: run {
            holder.tvDiscount.visibility = View.GONE
        }
        Glide.with(holder.itemView.context)
            .load(restaurant.imageUrl)
            .into(holder.ivRestaurant)
    }

    override fun getItemCount() = restaurants.size

    fun submitList(newList: List<Restaurant>) {
        restaurants = newList
        notifyDataSetChanged()
    }
}