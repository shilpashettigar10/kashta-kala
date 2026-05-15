package com.example.kashtakala.ui.adapters

import android.view.Gravity
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.kashtakala.R
import com.example.kashtakala.data.entities.ChatMessage
import com.example.kashtakala.databinding.ItemChatBinding

class ChatAdapter(private val messages: MutableList<ChatMessage>) :
    RecyclerView.Adapter<ChatAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemChatBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemChatBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val chat = messages[position]
        holder.binding.tvMessage.text = chat.message

        val params = holder.binding.cardMessage.layoutParams as LinearLayout.LayoutParams
        if (chat.isUser) {
            params.gravity = Gravity.END
            holder.binding.cardMessage.setCardBackgroundColor(
                ContextCompat.getColor(holder.itemView.context, R.color.purple_200)
            )
        } else {
            params.gravity = Gravity.START
            holder.binding.cardMessage.setCardBackgroundColor(
                ContextCompat.getColor(holder.itemView.context, R.color.teal_200)
            )
        }
        holder.binding.cardMessage.layoutParams = params
    }

    override fun getItemCount() = messages.size

    fun addMessage(message: ChatMessage) {
        messages.add(message)
        notifyItemInserted(messages.size - 1)
    }
}