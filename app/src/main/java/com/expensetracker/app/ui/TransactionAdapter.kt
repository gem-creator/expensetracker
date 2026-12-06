package com.expensetracker.app.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.expensetracker.app.R
import com.expensetracker.app.databinding.ItemTransactionBinding
import com.expensetracker.app.model.Transaction
import com.bumptech.glide.Glide

class TransactionAdapter(
    private val transactions: List<Transaction>,
    private val onDelete: (Long) -> Unit
) : RecyclerView.Adapter<TransactionAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemTransactionBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTransactionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val transaction = transactions[position]
        val b = holder.binding
        b.transaction = transaction
        b.executePendingBindings()

        val iconRes = when (transaction.category.toLowerCase()) {
            "food" -> R.drawable.ic_food
            "transport" -> R.drawable.ic_transport
            "shopping" -> R.drawable.ic_shopping
            "bills" -> R.drawable.ic_bills
            "entertainment" -> R.drawable.ic_entertainment
            "health" -> R.drawable.ic_health
            "salary" -> R.drawable.ic_salary
            else -> R.drawable.ic_other
        }
        b.ivCategoryIcon.setImageResource(iconRes)

        b.root.setOnLongClickListener {
            onDelete(transaction.id)
            true
        }
    }

    override fun getItemCount(): Int = transactions.size
}
