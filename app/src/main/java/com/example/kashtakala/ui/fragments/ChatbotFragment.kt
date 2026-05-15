package com.example.kashtakala.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.kashtakala.data.entities.ChatMessage
import com.example.kashtakala.ui.adapters.ChatAdapter
import com.example.kashtakala.databinding.FragmentChatbotBinding
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.launch

class ChatbotFragment : Fragment() {

    private var _binding: FragmentChatbotBinding? = null
    private val binding get() = _binding!!
    private lateinit var chatAdapter: ChatAdapter
    private val messages = mutableListOf<ChatMessage>()
    private var generativeModel: GenerativeModel? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatbotBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        chatAdapter = ChatAdapter(messages)
        binding.rvChat.adapter = chatAdapter

        // Initialize Gemini model safely
        try {
            generativeModel = GenerativeModel(
                modelName = "gemini-pro",
                apiKey = "YOUR_API_KEY_HERE" 
            )
        } catch (e: Exception) {
            Toast.makeText(context, "AI Init Error: ${e.message}", Toast.LENGTH_SHORT).show()
        }

        binding.btnSend.setOnClickListener {
            val userText = binding.etMessage.text.toString()
            if (userText.isNotEmpty()) {
                sendMessage(userText)
            }
        }
    }

    private fun sendMessage(userText: String) {
        if (generativeModel == null) {
            Toast.makeText(context, "AI not initialized. Check API Key.", Toast.LENGTH_SHORT).show()
            return
        }

        val userMsg = ChatMessage(userText, true)
        chatAdapter.addMessage(userMsg)
        binding.etMessage.text.clear()
        binding.rvChat.scrollToPosition(messages.size - 1)

        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val response = generativeModel?.generateContent(userText)
                val aiMsg = ChatMessage(response?.text ?: "No response from AI", false)
                chatAdapter.addMessage(aiMsg)
                binding.rvChat.scrollToPosition(messages.size - 1)
            } catch (e: Exception) {
                val errorMsg = ChatMessage("Error: ${e.message}", false)
                chatAdapter.addMessage(errorMsg)
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}