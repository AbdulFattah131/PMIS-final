package com.example.pmis_android_studio.ui.screens.health_insights

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.data.models.WellnessEntryModel
import java.text.SimpleDateFormat
import java.util.*

class WellnessEntryAdapter(private var items: List<WellnessEntryModel>) : RecyclerView.Adapter<WellnessEntryAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvDate: TextView = view.findViewById(R.id.tvWellnessDate)
        val tvNote: TextView = view.findViewById(R.id.tvWellnessNote)
        val tvStats: TextView = view.findViewById(R.id.tvWellnessStats)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_wellness_entry, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        val df = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        holder.tvDate.text = df.format(Date(item.date))
        holder.tvNote.text = item.note ?: ""
        holder.tvStats.text = "Mood: ${item.mood} • Sleep: ${item.sleepHours}h"
    }

    override fun getItemCount(): Int = items.size

    fun update(newItems: List<WellnessEntryModel>) {
        items = newItems
        notifyDataSetChanged()
    }
}

