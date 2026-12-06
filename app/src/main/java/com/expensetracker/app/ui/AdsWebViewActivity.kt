package com.expensetracker.app.ui

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.expensetracker.app.R
import com.expensetracker.app.databinding.ActivityAdsWebviewBinding
import com.expensetracker.app.utils.AdUtils

class AdsWebViewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdsWebviewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdsWebviewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adUrl = intent.getStringExtra("ad_url") ?: ""
        val adType = intent.getStringExtra("ad_type") ?: ""

        binding.webviewAd.settings.javaScriptEnabled = true
        binding.webviewAd.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                binding.tvAdLoading.visibility = android.view.View.GONE
                binding.btnCloseAd.visibility = android.view.View.VISIBLE
                Toast.makeText(this@AdsWebViewActivity, "Ad loaded", Toast.LENGTH_SHORT).show()
            }
        }
        binding.webviewAd.loadUrl(adUrl)

        binding.btnCloseAd.setOnClickListener {
            finish()
        }
    }
}
