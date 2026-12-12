package com.itclimb.themoviedb.data.remote

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

object ApiClient {
    private const val BASE_URL =
        "https://api.themoviedb.org/3/"

    private val okHttpClient by lazy {
        OkHttpClient.Builder()
            .build()
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }


    //    fun getInstance(): ApiService {
//        return ApiClient.retrofit.create<ApiService>()
//    }
    val apiService: ApiService by lazy {
        retrofit.create<ApiService>()
    }
}