package com.example.kashtakala.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.kashtakala.data.entities.FurnitureItem
import com.example.kashtakala.ui.adapters.FurnitureAdapter
import com.example.kashtakala.databinding.FragmentPortfolioBinding

class PortfolioFragment : Fragment() {

    private var _binding: FragmentPortfolioBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPortfolioBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Mock portfolio data
        val portfolioList = listOf(
            FurnitureItem(1, "Classic Desk", "Handcrafted oak desk", "Completed", android.R.drawable.ic_menu_gallery),
            FurnitureItem(2, "Wall Shelf", "Minimalist wall shelf", "Completed", android.R.drawable.ic_menu_gallery)
        )

        binding.rvPortfolio.adapter = FurnitureAdapter(portfolioList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}