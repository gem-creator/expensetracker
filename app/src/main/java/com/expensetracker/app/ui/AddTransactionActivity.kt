package com.expensetracker.app.ui

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.expensetracker.app.R
import com.expensetracker.app.databinding.FragmentAddTransactionBinding
import com.expensetracker.app.database.AppDatabase
import com.expensetracker.app.model.Transaction
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Locale

class AddTransactionActivity : AppCompatActivity() {

    private lateinit var binding: FragmentAddTransactionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = FragmentAddTransactionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup category dropdown
        val categories = resources.getStringArray(R.array.all_categories)
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, categories)
        binding.etCategory.setAdapter(adapter)
        binding.etCategory.setOnClickListener { binding.etCategory.showDropDown() }

        binding.btnSave.setOnClickListener { saveTransaction() }
    }

    private fun saveTransaction() {
        val title = binding.etTitle.text.toString().trim()
        val amountStr = binding.etAmount.text.toString().trim()
        val category = binding.etCategory.text.toString().trim()
        val isIncome = binding.rbIncome.isChecked

        if (title.isEmpty() || amountStr.isEmpty() || category.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val amount = amountStr.toDoubleOrNull() ?: 0.0
        val type = if (isIncome) "income" else "expense"
        val date = SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault()).format(java.util.Date())
        val timestamp = java.util.Date().time

        val transaction = Transaction(
            title = title,
            amount = amount,
            category = category,
            type = type,
            date = date,
            timestamp = timestamp
        )

        androidx.lifecycle.lifecycleScope.launch {
            val db = AppDatabase.getDatabase(this)
            db.transactionDao().insert(transaction)
            withContext(Dispatchers.Main) {
                Toast.makeText(this, R.string.txn_add_success, Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
