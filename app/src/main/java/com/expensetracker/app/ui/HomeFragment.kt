package com.expensetracker.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.expensetracker.app.R
import com.expensetracker.app.databinding.FragmentHomeBinding
import com.expensetracker.app.database.AppDatabase
import com.expensetracker.app.model.Transaction
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.fabAdd.setOnClickListener {
            val intent = Intent(requireActivity(), AddTransactionActivity::class.java)
            startActivity(intent)
        }

        loadData()
    }

    private fun loadData() {
        lifecycleScope.launch {
            val db = AppDatabase.getDatabase(requireContext())
            val dao = db.transactionDao()

            val allTransactions = dao.getAll().toMutableList()
            val income = dao.getTotalIncome() ?: 0.0
            val expense = dao.getTotalExpense() ?: 0.0
            val balance = income - expense

            withContext(Dispatchers.Main) {
                binding.tvBalanceAmount.text = "$balance"
                binding.tvIncomeAmount.text = "+$income"
                binding.tvExpenseAmount.text = "-$expense"

                if (allTransactions.isEmpty()) {
                    binding.emptyState.visibility = View.VISIBLE
                    binding.rvTransactions.visibility = View.GONE
                } else {
                    binding.emptyState.visibility = View.GONE
                    binding.rvTransactions.visibility = View.VISIBLE
                    val adapter = TransactionAdapter(allTransactions) { id ->
                        deleteTransaction(id)
                    }
                    binding.rvTransactions.adapter = adapter
                }
            }
        }
    }

    private fun deleteTransaction(id: Long) {
        lifecycleScope.launch {
            val db = AppDatabase.getDatabase(requireContext())
            db.transactionDao().delete(id)
            withContext(Dispatchers.Main) {
                Toast.makeText(requireContext(), R.string.msg_deleted, Toast.LENGTH_SHORT).show()
                loadData()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        loadData()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
