package com.example.pmis_android_studio.ui.screens.health_insights

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.pmis_android_studio.R

class WellnessAdapter(private val items: List<String>) :
    RecyclerView.Adapter<WellnessAdapter.WellnessViewHolder>() {

    inner class WellnessViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvCardTitle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WellnessViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_wellness_card, parent, false)
        return WellnessViewHolder(view)
    }

    override fun onBindViewHolder(holder: WellnessViewHolder, position: Int) {
        holder.title.text = items[position]
    }

    override fun getItemCount(): Int = items.size
}