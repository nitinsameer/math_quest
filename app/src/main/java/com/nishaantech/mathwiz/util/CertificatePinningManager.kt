package com.nishaantech.mathwiz.util

import okhttp3.CertificatePinner
import okhttp3.OkHttpClient

object CertificatePinningManager {

    fun createPinnedClient(): OkHttpClient {
        val certificatePinner = CertificatePinner.Builder()
            // Add your API domain pins here when you have backend APIs
            // .add("api.yourdomain.com", "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=")
            .build()

        return OkHttpClient.Builder()
            .certificatePinner(certificatePinner)
            .build()
    }

    fun logCertificatePinningInfo() {
        Logger.info("Security", "Certificate pinning configured (no pins yet - add when backend is ready)")
    }
}
