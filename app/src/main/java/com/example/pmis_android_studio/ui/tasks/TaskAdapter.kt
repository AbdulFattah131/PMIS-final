package com.example.pmis_android_studio.ui.tasks

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.data.models.TaskItem

class TaskAdapter(
    private var tasks: List<TaskItem>,
    private val onClick: (TaskItem) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(val textView: TextView) :
        RecyclerView.ViewHolder(textView)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false) as TextView
        return TaskViewHolder(view)
    }

    override fun getItemCount() = tasks.size

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]
        holder.textView.text = task.title

        if (task.isDone) {
            holder.textView.paintFlags =
                holder.textView.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
            holder.textView.alpha = 0.5f
        } else {
            holder.textView.paintFlags =
                holder.textView.paintFlags and android.graphics.Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.textView.alpha = 1f
        }
        holder.textView.setOnClickListener {
            onClick(task)
        }
    }

    fun update(newTasks: List<TaskItem>) {
        tasks = newTasks
        notifyDataSetChanged()
    }
}