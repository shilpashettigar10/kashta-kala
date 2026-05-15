package com.example.kashtakala.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.kashtakala.databinding.FragmentEstimatorBinding

class EstimatorFragment : Fragment() {

    private var _binding: FragmentEstimatorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEstimatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnCalculate.setOnClickListener {
            val length = binding.etLength.text.toString().toDoubleOrNull() ?: 0.0
            val width = binding.etWidth.text.toString().toDoubleOrNull() ?: 0.0
            val height = binding.etHeight.text.toString().toDoubleOrNull() ?: 0.0

            val area = length * width
            val volume = length * width * height
            val woodCost = volume * 200 // Mock price per cubic ft

            binding.tvResult.visibility = View.VISIBLE
            binding.tvResult.text = """
                Total Area: $area sq. ft
                Total Volume: $volume cubic ft
                Estimated Wood Cost: $$woodCost
            """.trimIndent()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}