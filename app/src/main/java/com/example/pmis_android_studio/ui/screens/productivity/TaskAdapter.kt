package com.example.pmis_android_studio.ui.screens.productivity

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.data.models.TaskModel
import java.text.SimpleDateFormat
import java.util.*

class TaskAdapter(private val onToggle: (TaskModel) -> Unit) : ListAdapter<TaskModel, TaskAdapter.VH>(Diff()) {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvTaskTitle)
        val tvMeta: TextView = view.findViewById(R.id.tvTaskMeta)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_task_card, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = getItem(position)
        holder.tvTitle.text = item.title
        val df = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val created = df.format(Date(item.createdAt))
        holder.tvMeta.text = holder.itemView.context.getString(R.string.created_label, created)

        holder.itemView.setOnClickListener {
            onToggle(item)
        }
    }

    class Diff : DiffUtil.ItemCallback<TaskModel>() {
        override fun areItemsTheSame(oldItem: TaskModel, newItem: TaskModel): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: TaskModel, newItem: TaskModel): Boolean = oldItem == newItem
    }
}
