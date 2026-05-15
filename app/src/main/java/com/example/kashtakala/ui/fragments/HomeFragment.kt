package com.example.kashtakala.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.kashtakala.R
import com.example.kashtakala.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.cardCatalog.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_catalogFragment)
        }
        binding.cardEstimator.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_estimatorFragment)
        }
        binding.cardCalculator.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_calculatorFragment)
        }
        binding.cardChatbot.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_chatbotFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}