package com.example.android_clean_architecture.domain.repository

import com.example.android_clean_architecture.domain.model.Movie

/**
 * Domain Repository Interface: Defines the contract for data operations.
 * The implementation will reside in the :data module.
 */
interface MovieRepository {
    suspend fun getMovies(): List<Movie>
    suspend fun searchMovies(query: String): List<Movie>
}
