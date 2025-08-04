package com.example.loginext_casestudy.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.loginext_casestudy.R
import com.example.loginext_casestudy.model.Collection

class CollectionAdapter : RecyclerView.Adapter<CollectionAdapter.CollectionViewHolder>() {
    private var collections = listOf<Collection>()

    inner class CollectionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivCollection: ImageView = itemView.findViewById(R.id.ivCollection)
        val tvCollectionName: TextView = itemView.findViewById(R.id.tvCollectionName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CollectionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_collection, parent, false)
        return CollectionViewHolder(view)
    }

    override fun onBindViewHolder(holder: CollectionViewHolder, position: Int) {
        val collection = collections[position]
        holder.tvCollectionName.text = collection.name
        Glide.with(holder.itemView.context)
            .load(collection.imageUrl)
            .into(holder.ivCollection)
    }

    override fun getItemCount() = collections.size

    fun submitList(newList: List<Collection>) {
        collections = newList
        notifyDataSetChanged()
    }
}