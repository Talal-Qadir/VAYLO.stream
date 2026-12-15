package com.cinetheta.app.ads

import android.app.Activity
import android.content.Context
import android.util.Log
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback

object AdManager {
    private const val TAG = "VAYLO-AdManager"

    @Volatile private var interstitialAd: InterstitialAd? = null
    @Volatile private var rewardedAd: RewardedAd? = null

    fun initialize(context: Context) {
        if (!AdConfiguration.enabled) return

        try {
            MobileAds.initialize(context) { status ->
                Log.i(TAG, "AdMob initialized: ${status.adapterStatusMap.keys}")
            }
        } catch (t: Throwable) {
            Log.e(TAG, "AdMob initialization failed", t)
        }
    }

    fun loadInterstitial(context: Context) {
        if (!AdConfiguration.enabled) return

        InterstitialAd.load(
            context,
            AdConfiguration.interstitialId,
            AdRequest.Builder().build(),
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    interstitialAd = ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    interstitialAd = null
                    Log.w(TAG, "Interstitial no-fill/error: ${error.code} ${error.message}")
                }
            }
        )
    }

    fun showInterstitial(context: Context, onUnavailable: () -> Unit = {}) {
        if (!AdConfiguration.enabled) {
            onUnavailable()
            return
        }

        val ad = interstitialAd
        if (ad == null) {
            loadInterstitial(context)
            onUnavailable()
            return
        }

        val activity = context as? Activity
        if (activity == null) {
            onUnavailable()
            return
        }

        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                interstitialAd = null
                loadInterstitial(context)
            }

            override fun onAdFailedToShowFullScreenContent(error: AdError) {
                interstitialAd = null
                onUnavailable()
            }
        }
        ad.show(activity)
    }

    fun loadRewarded(context: Context) {
        if (!AdConfiguration.enabled) return

        RewardedAd.load(
            context,
            AdConfiguration.rewardedId,
            AdRequest.Builder().build(),
            object : RewardedAdLoadCallback() {
                override fun onAdLoaded(ad: RewardedAd) {
                    rewardedAd = ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    rewardedAd = null
                    Log.w(TAG, "Rewarded no-fill/error: ${error.code} ${error.message}")
                }
            }
        )
    }

    fun showRewarded(activity: Activity, onReward: () -> Unit, onUnavailable: () -> Unit) {
        if (!AdConfiguration.enabled) {
            onUnavailable()
            return
        }

        val ad = rewardedAd
        if (ad == null) {
            loadRewarded(activity)
            onUnavailable()
            return
        }

        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                rewardedAd = null
                loadRewarded(activity)
            }

            override fun onAdFailedToShowFullScreenContent(error: AdError) {
                rewardedAd = null
                onUnavailable()
            }
        }

        ad.show(activity) { onReward() }
    }
}
