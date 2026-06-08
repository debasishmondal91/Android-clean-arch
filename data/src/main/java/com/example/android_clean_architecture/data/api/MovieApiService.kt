package com.example.android_clean_architecture.data.api

import com.example.android_clean_architecture.data.model.MovieDto
import com.example.android_clean_architecture.data.model.MovieSearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit Service: Defines the API endpoints.
 */
interface MovieApiService {
    @GET("shows")
    suspend fun getMovies(): List<MovieDto>

    @GET("search/shows")
    suspend fun searchMovies(@Query("q") query: String): List<MovieSearchResponse>

    companion object {
        const val BASE_URL = "https://api.tvmaze.com/"
    }
}
