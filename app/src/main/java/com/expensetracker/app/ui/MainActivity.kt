package com.expensetracker.app.ui

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.expensetracker.app.R
import com.expensetracker.app.databinding.ActivityMainBinding
import com.expensetracker.app.utils.AdUtils

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Show Home fragment by default
        supportFragmentManager.beginTransaction()
            .replace(R.id.nav_host, HomeFragment())
            .commit()

        // Bottom navigation
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host, HomeFragment())
                        .commit()
                    true
                }
                R.id.nav_history -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host, HistoryFragment())
                        .commit()
                    true
                }
                R.id.nav_ads -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host, AdsFragment())
                        .commit()
                    true
                }
                R.id.nav_settings -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host, SettingsFragment())
                        .commit()
                    true
                }
                else -> false
            }
        }

        binding.fabAdd.setOnClickListener {
            val intent = Intent(this, AddTransactionActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return super.onOptionsItemSelected(item)
    }
}
