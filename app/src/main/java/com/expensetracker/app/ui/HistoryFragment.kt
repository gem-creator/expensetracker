package com.expensetracker.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.expensetracker.app.R
import com.expensetracker.app.databinding.FragmentHistoryBinding
import com.expensetracker.app.database.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadData()
    }

    private fun loadData() {
        lifecycleScope.launch {
            val db = AppDatabase.getDatabase(requireContext())
            val transactions = db.transactionDao().getAll()

            withContext(Dispatchers.Main) {
                if (transactions.isEmpty()) {
                    binding.emptyState.visibility = View.VISIBLE
                    binding.rvHistory.visibility = View.GONE
                } else {
                    binding.emptyState.visibility = View.GONE
                    binding.rvHistory.visibility = View.VISIBLE
                    val adapter = TransactionAdapter(transactions) { id ->
                        deleteTransaction(id)
                    }
                    binding.rvHistory.adapter = adapter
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
