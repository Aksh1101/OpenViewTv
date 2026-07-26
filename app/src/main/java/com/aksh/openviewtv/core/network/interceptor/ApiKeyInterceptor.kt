package com.aksh.openviewtv.core.network.interceptor

import com.aksh.openviewtv.BuildConfig
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class ApiKeyInterceptor @Inject constructor() : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {

        val apiKey = BuildConfig.PIXABAY_API_KEY
        println("PIXABAY KEY = '$apiKey'")

        val request = chain.request()

        val url = request.url.newBuilder()
            .addQueryParameter("key", BuildConfig.PIXABAY_API_KEY)
            .build()

        val newRequest = request.newBuilder()
            .url(url)
            .build()

        return chain.proceed(newRequest)
    }
}