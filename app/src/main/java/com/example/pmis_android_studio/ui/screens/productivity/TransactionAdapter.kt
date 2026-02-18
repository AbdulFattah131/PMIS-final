package com.example.pmis_android_studio.ui.screens.productivity

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.pmis_android_studio.R
import com.example.pmis_android_studio.data.models.TransactionModel
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

class TransactionAdapter : ListAdapter<TransactionModel, TransactionAdapter.VH>(DiffCallback()) {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvAmount: TextView = view.findViewById(R.id.tvTxnAmount)
        val tvCategory: TextView = view.findViewById(R.id.tvTxnCategory)
        val tvDate: TextView = view.findViewById(R.id.tvTxnDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_transaction, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = getItem(position)
        val nf = NumberFormat.getCurrencyInstance(Locale.getDefault())
        val amountText = nf.format(item.amount)
        holder.tvAmount.text = if (item.type == "expense") "- $amountText" else "+ $amountText"
        val color = if (item.type == "expense") R.color.expense_red else R.color.income_green
        holder.tvAmount.setTextColor(ContextCompat.getColor(holder.itemView.context, color))
        holder.tvCategory.text = item.category
        val df = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        holder.tvDate.text = df.format(Date(item.date))
    }

    class DiffCallback : DiffUtil.ItemCallback<TransactionModel>() {
        override fun areItemsTheSame(oldItem: TransactionModel, newItem: TransactionModel): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: TransactionModel, newItem: TransactionModel): Boolean = oldItem == newItem
    }
}
