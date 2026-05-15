package com.example.kashtakala.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.kashtakala.data.db.AppDatabase
import com.example.kashtakala.data.entities.Quotation
import com.example.kashtakala.databinding.FragmentCalculatorBinding
import kotlinx.coroutines.launch

class CalculatorFragment : Fragment() {

    private var _binding: FragmentCalculatorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val db = AppDatabase.getDatabase(requireContext())

        binding.btnSaveQuote.setOnClickListener {
            val wood = binding.etWoodCost.text.toString().toDoubleOrNull() ?: 0.0
            val labor = binding.etLaborCost.text.toString().toDoubleOrNull() ?: 0.0
            val extra = binding.etExtraCharges.text.toString().toDoubleOrNull() ?: 0.0

            val total = wood + labor + extra
            binding.tvTotal.text = "Total Amount: $$total"

            val quotation = Quotation(
                woodCost = wood,
                laborCost = labor,
                extraCharges = extra,
                totalAmount = total
            )

            lifecycleScope.launch {
                db.quotationDao().insert(quotation)
                Toast.makeText(context, "Quotation Saved Successfully", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}