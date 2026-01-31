package com.example.pmis_android_studio.ui.screens.health_insights

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.pmis_android_studio.R

class AnalyticsAdapter(private val items: List<String>) :
    RecyclerView.Adapter<AnalyticsAdapter.AnalyticsViewHolder>() {

    class AnalyticsViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvCardTitle)
        val progress: ProgressBar = view.findViewById(R.id.pbCardProgress)
        val value: TextView = view.findViewById(R.id.tvCardValue)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnalyticsViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_analytics_card, parent, false)
        return AnalyticsViewHolder(view)
    }

    override fun onBindViewHolder(holder: AnalyticsViewHolder, position: Int) {
        holder.title.text = items[position]
        holder.progress.progress = (50 + position * 10) // sample progress
        holder.value.text = "${(10 + position * 5)}%" // sample value
    }

    override fun getItemCount() = items.size
}