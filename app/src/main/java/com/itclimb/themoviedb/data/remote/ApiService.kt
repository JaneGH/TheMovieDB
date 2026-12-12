package com.itclimb.themoviedb.data.remote

import com.itclimb.themoviedb.data.remote.dto.MovieResult
import com.itclimb.themoviedb.data.remote.dto.PopularResult
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("movie/popular")
    suspend fun getPopular(
        @Query("api_key") apiKey:String = "69e551647c5e8f1c1630b80b4487025a",
        @Query("page") page:String = "2"
    ): PopularResult

}