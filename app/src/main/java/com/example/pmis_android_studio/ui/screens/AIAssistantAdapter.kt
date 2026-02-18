package com.example.pmis_android_studio.ui.screens

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.data.models.AiRequestModel
import java.text.SimpleDateFormat
import java.util.*

class AIAssistantAdapter(private var items: List<AiRequestModel>) : RecyclerView.Adapter<AIAssistantAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvPrompt: TextView = view.findViewById(R.id.tvAiPrompt)
        val tvResponse: TextView = view.findViewById(R.id.tvAiResponse)
        val tvDate: TextView = view.findViewById(R.id.tvAiDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_ai_request, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.tvPrompt.text = item.prompt
        holder.tvResponse.text = item.response
        val df = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        holder.tvDate.text = df.format(Date(item.date))
    }

    override fun getItemCount(): Int = items.size

    fun update(newItems: List<AiRequestModel>) {
        items = newItems
        notifyDataSetChanged()
    }
}

