package com.example.kashtakala.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.kashtakala.data.entities.FurnitureItem
import com.example.kashtakala.ui.adapters.FurnitureAdapter
import com.example.kashtakala.databinding.FragmentCatalogBinding

class CatalogFragment : Fragment() {

    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCatalogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val furnitureList = listOf(
            FurnitureItem(1, "Modern Sofa", "Comfortable 3-seater sofa", "Est: $450", android.R.drawable.ic_menu_gallery),
            FurnitureItem(2, "King Size Bed", "Teak wood durable bed", "Est: $800", android.R.drawable.ic_menu_gallery),
            FurnitureItem(3, "Wooden Cabinet", "Elegant storage solution", "Est: $300", android.R.drawable.ic_menu_gallery),
            FurnitureItem(4, "Dining Table", "6-seater dining set", "Est: $600", android.R.drawable.ic_menu_gallery),
            FurnitureItem(5, "TV Unit", "Modern wall mounted unit", "Est: $250", android.R.drawable.ic_menu_gallery)
        )

        binding.rvCatalog.adapter = FurnitureAdapter(furnitureList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}