package com.itclimb.themoviedb.data

import com.itclimb.themoviedb.BuildConfig
import okhttp3.Interceptor
import okhttp3.Response

import okhttp3.HttpUrl.Companion.toHttpUrl

class TmdbAuthInterceptor : Interceptor {

    private val baseUrl = BuildConfig.BASE_URL.toHttpUrl()

    override fun intercept(
        chain: Interceptor.Chain
    ): Response {

        val original = chain.request()

        if (original.url.host != baseUrl.host ||
            original.url.scheme != baseUrl.scheme ||
            original.url.port != baseUrl.port
        ) {
            return chain.proceed(original)
        }

        val request = original.newBuilder()
            .header(
                "Authorization",
                "Bearer ${BuildConfig.TMDB_TOKEN}"
            )
            .header("Accept", "application/json")
            .build()

        return chain.proceed(request)
    }
}