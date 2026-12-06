package com.expensetracker.app.utils

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast

object AdUtils {

    // ==================== ADSTERRA CONFIGURATION ====================
    // REPLACE THESE WITH YOUR OWN ADSTERRA AD TAGS FROM https://adsterra.com

    // Direct link ad (opens in browser/WebView when clicked)
    const val ADSTERRA_DIRECT_LINK = "https://your-adsterra-direct-link.com"

    // Popunder URL
    const val ADSTERRA_POPUNDER_URL = "https://your-adsterra-popunder.com"

    // Native ad destination URL
    const val ADSTERRA_NATIVE_URL = "https://your-adsterra-native.com"

    // Banner ad URL (WebView)
    const val ADSTERRA_BANNER_URL = "https://your-adsterra-banner.com"

    // Interstitial ad URL
    const val ADSTERRA_INTERSTITIAL_URL = "https://your-adsterra-interstitial.com"

    // ==================== AD HELPER METHODS ====================

    fun showBannerAd(webView: WebView, context: Context) {
        webView.settings.javaScriptEnabled = true
        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                Toast.makeText(context, "Banner ad loaded", Toast.LENGTH_SHORT).show()
            }
            override fun onReceivedError(view: WebView?, errorCode: Int, description: String?, failingUrl: String?) {
                super.onReceivedError(view, errorCode, description, failingUrl)
                Toast.makeText(context, "Ad failed to load", Toast.LENGTH_SHORT).show()
            }
        }
        webView.loadUrl(ADSTERRA_BANNER_URL)
    }

    fun showInterstitialAd(activity: Activity) {
        val intent = Intent(activity, AdsWebViewActivity::class.java)
        intent.putExtra("ad_type", "interstitial")
        intent.putExtra("ad_url", ADSTERRA_INTERSTITIAL_URL)
        activity.startActivity(intent)
        Toast.makeText(activity, "Opening interstitial ad...", Toast.LENGTH_SHORT).show()
    }

    fun showPopunderAd(activity: Activity) {
        // Popunder opens in a new WebView activity
        val intent = Intent(activity, AdsWebViewActivity::class.java)
        intent.putExtra("ad_type", "popunder")
        intent.putExtra("ad_url", ADSTERRA_POPUNDER_URL)
        activity.startActivity(intent)
        Toast.makeText(activity, "Popunder ad opened", Toast.LENGTH_SHORT).show()
    }

    fun showNativeAdClick(activity: Activity) {
        val intent = Intent(activity, AdsWebViewActivity::class.java)
        intent.putExtra("ad_type", "native")
        intent.putExtra("ad_url", ADSTERRA_NATIVE_URL)
        activity.startActivity(intent)
        Toast.makeText(activity, "Native ad clicked", Toast.LENGTH_SHORT).show()
    }

    fun trackAdClick(context: Context) {
        context.dataStore.edit { preferences ->
            val current = preferences[com.expensetracker.app.utils.ExpenseApp.AD_CLICKS_KEY] ?: 0L
            preferences[com.expensetracker.app.utils.ExpenseApp.AD_CLICKS_KEY] = current + 1
        }
        Toast.makeText(context, "Ad click tracked", Toast.LENGTH_SHORT).show()
    }

    fun getAdClickCount(context: Context): Long {
        return context.dataStore.data.first()[com.expensetracker.app.utils.ExpenseApp.AD_CLICKS_KEY] ?: 0L
    }
}
