package com.example.kashtakala.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.kashtakala.data.entities.FurnitureItem
import com.example.kashtakala.databinding.ItemFurnitureBinding

class FurnitureAdapter(private val items: List<FurnitureItem>) :
    RecyclerView.Adapter<FurnitureAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemFurnitureBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFurnitureBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvName.text = item.name
        holder.binding.tvDescription.text = item.description
        holder.binding.tvPrice.text = item.price
        holder.binding.ivFurniture.setImageResource(item.imageResId)
    }

    override fun getItemCount() = items.size
}