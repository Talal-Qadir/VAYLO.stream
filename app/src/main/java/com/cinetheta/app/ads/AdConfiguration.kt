package com.cinetheta.app.ads

import com.cinetheta.app.BuildConfig

object AdConfiguration {
    val enabled: Boolean get() = BuildConfig.ADMOB_ENABLED

    const val TEST_APP_ID = "ca-app-pub-3940256099942544~3347511713"
    const val TEST_BANNER_ID = "ca-app-pub-3940256099942544/6300978111"
    const val TEST_INTERSTITIAL_ID = "ca-app-pub-3940256099942544/1033173712"
    const val TEST_REWARDED_ID = "ca-app-pub-3940256099942544/5224354917"
    const val TEST_NATIVE_ID = "ca-app-pub-3940256099942544/2247696110"

    val appId: String get() = BuildConfig.ADMOB_APP_ID
    val bannerId: String get() = BuildConfig.ADMOB_BANNER_ID
    val interstitialId: String get() = BuildConfig.ADMOB_INTERSTITIAL_ID
    val rewardedId: String get() = BuildConfig.ADMOB_REWARDED_ID
    val nativeId: String get() = BuildConfig.ADMOB_NATIVE_ID

    val usingTestIds: Boolean
        get() = appId == TEST_APP_ID ||
            bannerId == TEST_BANNER_ID ||
            interstitialId == TEST_INTERSTITIAL_ID ||
            rewardedId == TEST_REWARDED_ID ||
            nativeId == TEST_NATIVE_ID
}
