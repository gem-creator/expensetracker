package com.expensetracker.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.expensetracker.app.R
import com.expensetracker.app.databinding.FragmentAdsBinding
import com.expensetracker.app.utils.AdUtils

class AdsFragment : Fragment() {

    private var _binding: FragmentAdsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAdsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Banner Ad Button - opens WebView ad
        binding.btnBannerAd.setOnClickListener {
            val intent = android.content.Intent(requireContext(), AdsWebViewActivity::class.java)
            intent.putExtra("ad_type", "banner")
            intent.putExtra("ad_url", AdUtils.ADSTERRA_BANNER_URL)
            startActivity(intent)
        }

        // Interstitial Ad Button
        binding.btnInterstitialAd.setOnClickListener {
            AdUtils.showInterstitialAd(requireActivity())
        }

        // Popunder Ad Button
        binding.btnPopunderAd.setOnClickListener {
            AdUtils.showPopunderAd(requireActivity())
        }

        // Native Ad Click
        binding.btnNativeAdClick.setOnClickListener {
            AdUtils.showNativeAdClick(requireActivity())
            AdUtils.trackAdClick(requireContext())
            Toast.makeText(requireContext(), "Native ad clicked", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
